package com.classmanagement.backend.service.impl;

import com.classmanagement.backend.dto.exam.ExamListResponse;


import com.classmanagement.backend.dto.exam.CreateCompleteExamRequest;
import com.classmanagement.backend.dto.exam.CreateExamResponse;
import com.classmanagement.backend.service.exam.ExamCreationService;
import com.classmanagement.backend.entity.Exam;
import com.classmanagement.backend.entity.ExamAssignment;
import com.classmanagement.backend.entity.ExamAssignmentClass;
import com.classmanagement.backend.entity.ExamAttempt;
import com.classmanagement.backend.entity.enums.ExamAttemptStatus;
import com.classmanagement.backend.entity.enums.ExamAssignmentType;
import com.classmanagement.backend.exception.ConflictException;
import com.classmanagement.backend.repository.exam.ExamAssignmentClassRepository;
import com.classmanagement.backend.repository.exam.ExamAssignmentRepository;
import com.classmanagement.backend.repository.exam.ExamAttemptRepository;
import com.classmanagement.backend.repository.exam.ExamRepository;
import com.classmanagement.backend.repository.exam.ExamMediaRepository;
import com.classmanagement.backend.service.ExamService;
import com.classmanagement.backend.service.TeacherActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {

    private final ExamCreationService examCreationService;

    @Override
    public CreateExamResponse createCompleteExam(String username, CreateCompleteExamRequest request) {
        return examCreationService.create(username, request);
    }

    private final ExamRepository examRepository;
    private final ExamAssignmentRepository examAssignmentRepository;
    private final ExamAssignmentClassRepository examAssignmentClassRepository;
    private final ExamAttemptRepository examAttemptRepository;
    private final ExamMediaRepository examMediaRepository;
    private final com.classmanagement.backend.repository.exam.ExamAttemptDataRepository attemptData;
    private final TeacherActivityService activityService;

    @Override
    @Transactional(readOnly = true, isolation = org.springframework.transaction.annotation.Isolation.REPEATABLE_READ)
    public List<com.classmanagement.backend.dto.exam.ClassExamResponse> getClassExams(String username, Long classId) {
        if (classId == null || classId <= 0) throw new IllegalArgumentException("classId phải lớn hơn 0");
        if (!attemptData.ownsExamClass(username, classId)) {
            throw new com.classmanagement.backend.exception.ResourceNotFoundException("Không tìm thấy lớp học của bạn");
        }
        return attemptData.classExams(classId);
    }

@Override
@Transactional(readOnly = true)
public List<ExamListResponse> getMyExams(String username) {

        // Query 1: lấy toàn bộ Exam của teacher hiện tại
        List<Exam> exams = examRepository.findAllByTeacher_Username(username);

        if (exams.isEmpty()) {
            return List.of();
        }

        List<Long> examIds = exams.stream()
                .map(Exam::getId)
                .toList();

        // Query 2: batch load Assignment của toàn bộ Exam
        List<ExamAssignment> assignments = examAssignmentRepository.findAllByExam_IdIn(examIds);

        if (assignments.isEmpty()) {
            return exams.stream()
                    .map(exam -> toResponse(exam, 0L, 0L, List.of()))
                    .toList();
        }

        List<Long> assignmentIds = assignments.stream()
                .map(ExamAssignment::getId)
                .toList();

        /*
         * Mapping:
         *
         * assignmentId -> examId
         *
         * Dùng map này để các bước sau không phải truy cập ngược
         * assignment.getExam() nhiều lần.
         */
        Map<Long, Long> examIdByAssignmentId = new HashMap<>();

        for (ExamAssignment assignment : assignments) {
            examIdByAssignmentId.put(
                    assignment.getId(),
                    assignment.getExam().getId());
        }

        Map<Long, ExamAssignment> latestAssignmentByExamId = new HashMap<>();
        for (ExamAssignment assignment : assignments) {
            latestAssignmentByExamId.merge(
                    assignment.getExam().getId(),
                    assignment,
                    (current, candidate) -> candidate.getId() > current.getId() ? candidate : current);
        }

        List<Long> latestAssignmentIds = latestAssignmentByExamId.values().stream()
                .map(ExamAssignment::getId)
                .sorted()
                .toList();
        Map<Long, List<String>> targetNamesByAssignmentId = examAssignmentClassRepository
                .findTargetNames(latestAssignmentIds)
                .stream()
                .collect(Collectors.groupingBy(
                        ExamAssignmentClassRepository.AssignmentTargetName::getAssignmentId,
                        Collectors.mapping(
                                ExamAssignmentClassRepository.AssignmentTargetName::getName,
                                Collectors.toList())));

        // Query 3: batch load toàn bộ class assignment
        List<ExamAssignmentClass> assignmentClasses = examAssignmentClassRepository
                .findAllByAssignment_IdIn(assignmentIds);

        /*
         * examId -> Set<classId>
         *
         * Dùng Set để cùng một class không bị count 2 lần nếu Exam
         * từng có nhiều Assignment liên quan tới class đó.
         */
        Map<Long, Set<Long>> classIdsByExamId = new HashMap<>();

        for (ExamAssignmentClass assignmentClass : assignmentClasses) {

            Long assignmentId = assignmentClass.getId().getAssignmentId();

            Long examId = examIdByAssignmentId.get(assignmentId);

            if (examId == null) {
                continue;
            }

            classIdsByExamId
                    .computeIfAbsent(
                            examId,
                            ignored -> new HashSet<>())
                    .add(assignmentClass.getId().getClassId());
        }

        // Query 4: chỉ lấy Attempt đã nộp / đã chấm
        List<ExamAttempt> submittedAttempts = examAttemptRepository
                .findAllByAssignment_IdInAndStatusIn(
                        assignmentIds,
                        List.of(
                                ExamAttemptStatus.SUBMITTED,
                                ExamAttemptStatus.GRADED));

        /*
         * examId -> submittedCount
         */
        Map<Long, Long> submittedCountByExamId = new HashMap<>();

        for (ExamAttempt attempt : submittedAttempts) {

            Long assignmentId = attempt.getAssignment().getId();

            Long examId = examIdByAssignmentId.get(assignmentId);

            if (examId == null) {
                continue;
            }

            submittedCountByExamId.merge(
                    examId,
                    1L,
                    Long::sum);
        }

        // Không query DB thêm từ đây.
        return exams.stream()
                .map(exam -> {

                    long submittedCount = submittedCountByExamId.getOrDefault(
                            exam.getId(),
                            0L);

                    long assignedClassCount = classIdsByExamId
                            .getOrDefault(
                                    exam.getId(),
                                    Set.of())
                            .size();
                    List<String> assignedTo = assignedTo(
                            latestAssignmentByExamId.get(exam.getId()),
                            targetNamesByAssignmentId);

                    return toResponse(
                            exam,
                            submittedCount,
                            assignedClassCount,
                            assignedTo);
                })
                .toList();
    }

    private List<String> assignedTo(
            ExamAssignment assignment,
            Map<Long, List<String>> targetNamesByAssignmentId) {
        if (assignment == null) {
            return List.of();
        }
        if (assignment.getAssignmentType() == ExamAssignmentType.ALL) {
            return List.of("Tất cả lớp");
        }
        String targetType = assignment.getAssignmentType() == ExamAssignmentType.CLASS
                ? "Lớp: "
                : "Học sinh: ";
        return targetNamesByAssignmentId.getOrDefault(assignment.getId(), List.of())
                .stream()
                .map(name -> targetType + name)
                .toList();
    }

    private ExamListResponse toResponse(
            Exam exam,
            long submittedCount,
            long assignedClassCount,
            List<String> assignedTo) {
        return new ExamListResponse(
                exam.getId(),
                exam.getSubject() != null
                        ? exam.getSubject().getId()
                        : null,
                exam.getSubject() != null
                        ? exam.getSubject().getName()
                        : null,
                exam.getTitle(),
                exam.getCode(),
                exam.getDescription(),
                exam.getGradeLevel(),
                exam.getPurpose(),
                submittedCount,
                exam.getStatus(),
                assignedClassCount,
                exam.getCreatedAt(),
                assignedTo);
    }

@Override
@Transactional
public void deleteExam(
                    Long examId,
                    String username,
                    boolean force) {
            Exam exam = examRepository
                            .findLockedByIdAndTeacher_Username(examId, username)
                            .orElseThrow(() -> new IllegalArgumentException(
                                            "Không tìm thấy đề thi."));

            if (!force) {
                    boolean hasAttempts = examAttemptRepository
                                    .existsByAssignment_Exam_Id(examId);

                    if (hasAttempts) {
                            throw new ConflictException(
                                            "Đề thi này đã có học sinh làm. "
                                                            + "Xóa đề sẽ xóa toàn bộ bài làm và kết quả liên quan. "
                                                            + "Bạn có chắc muốn xóa không?");
                    }
            }

            // Keep file paths/retries until storage deletion succeeds. This bulk
            // update and the cascade delete commit or roll back together.
            activityService.record(
                    exam.getTeacher().getId(),
                    "DELETE",
                    "EXAM",
                    exam.getId(),
                    null,
                    "Xóa đề thi: " + exam.getTitle());
            examMediaRepository.queueCleanupByExamId(examId, LocalDateTime.now());
            examRepository.delete(exam);
            examRepository.flush();
    }



}
