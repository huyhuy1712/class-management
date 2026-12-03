package com.classmanagement.backend.service.mapper;

import com.classmanagement.backend.dto.classroom.ClassroomResponse;
import com.classmanagement.backend.repository.projection.ClassroomSummaryProjection;
import com.classmanagement.backend.repository.projection.StudentClassroomSummaryProjection;

public final class ClassroomResponseMapper {
    private ClassroomResponseMapper() {}

    public static ClassroomResponse fromSummary(ClassroomSummaryProjection classroom) {
        return ClassroomResponse.builder()
                .id(classroom.getId()).name(classroom.getName()).code(classroom.getCode())
                .subjectId(classroom.getSubjectId()).subjectName(classroom.getSubjectName())
                .teacherId(classroom.getTeacherId()).teacherName(classroom.getTeacherName())
                .academicYear(classroom.getAcademicYear()).description(classroom.getDescription())
                .status(classroom.getStatus()).createdAt(classroom.getCreatedAt())
                .updatedAt(classroom.getUpdatedAt()).build();
    }

    public static ClassroomResponse fromStudentSummary(StudentClassroomSummaryProjection classroom) {
        return ClassroomResponse.builder()
                .id(classroom.getId()).name(classroom.getName()).code(classroom.getCode())
                .subjectId(classroom.getSubjectId()).subjectName(classroom.getSubjectName())
                .teacherId(classroom.getTeacherId()).teacherName(classroom.getTeacherName())
                .teacherPhone(classroom.getTeacherPhone())
                .academicYear(classroom.getAcademicYear()).description(classroom.getDescription())
                .status(classroom.getStatus()).createdAt(classroom.getCreatedAt())
                .updatedAt(classroom.getUpdatedAt()).build();
    }
}
