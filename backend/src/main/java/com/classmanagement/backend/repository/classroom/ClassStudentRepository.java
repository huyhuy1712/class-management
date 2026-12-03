package com.classmanagement.backend.repository.classroom;

import java.util.List;
import java.util.Collection;
import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.classmanagement.backend.repository.projection.ClassroomSummaryProjection;
import com.classmanagement.backend.repository.projection.StudentClassroomSummaryProjection;
import com.classmanagement.backend.entity.ClassStudent;
import com.classmanagement.backend.entity.compositeID.ClassStudentId;

public interface ClassStudentRepository
        extends JpaRepository<ClassStudent, ClassStudentId> {
    @Modifying
    @Query(value = """
            insert into class_students (class_id, student_id, joined_at)
            values (:classroomId, :studentId, CURRENT_TIMESTAMP)
            on conflict (class_id, student_id) do nothing
            """, nativeQuery = true)
    int insertMembershipIfAbsent(@Param("classroomId") Long classroomId, @Param("studentId") Long studentId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select cs from ClassStudent cs
            join fetch cs.student
            join fetch cs.classroom c
            join fetch c.teacher
            where c.id = :classroomId and cs.student.id = :studentId
            """)
    Optional<ClassStudent> findMembershipForUpdate(@Param("classroomId") Long classroomId,
                                                  @Param("studentId") Long studentId);

    @Query("""
            select c.id as id, c.name as name, c.code as code,
                   s.id as subjectId, s.name as subjectName,
                   t.id as teacherId, t.fullName as teacherName,
                   c.academicYear as academicYear, c.description as description,
                   c.status as status, c.createdAt as createdAt, c.updatedAt as updatedAt
            from ClassStudent cs
            join cs.classroom c
            left join c.subject s
            left join c.teacher t
            where cs.student.id = :studentId
            order by cs.joinedAt desc, c.id desc
            """)
    List<ClassroomSummaryProjection> findClassSummariesByStudentId(
            @Param("studentId") Long studentId);

    @Query("""
            select c.id as id, c.name as name, c.code as code,
                   s.id as subjectId, s.name as subjectName,
                   t.id as teacherId, t.fullName as teacherName, t.phone as teacherPhone,
                   c.academicYear as academicYear, c.description as description,
                   c.status as status, c.createdAt as createdAt, c.updatedAt as updatedAt
            from ClassStudent cs
            join cs.classroom c
            left join c.subject s
            left join c.teacher t
            where cs.student.id = :studentId
            order by cs.joinedAt desc, c.id desc
            """)
    List<StudentClassroomSummaryProjection> findStudentClassSummariesWithTeacherPhone(
            @Param("studentId") Long studentId);

    @Query("""
            select distinct cs.student.id from ClassStudent cs
            where cs.classroom.teacher.id = :teacherId
              and cs.classroom.status = com.classmanagement.backend.entity.enums.ClassroomStatus.ACTIVE
              and cs.student.id in :studentIds
            """)
    List<Long> findAssignableStudentIds(@Param("teacherId") Long teacherId,
                                      @Param("studentIds") Collection<Long> studentIds);

    boolean existsByClassroomIdAndStudentId(Long classroomId, Long studentId);
    boolean existsByClassroom_IdAndStudent_Username(Long classroomId, String username);
    @Query("select count(distinct cs.student.id) from ClassStudent cs where cs.classroom.teacher.id = :teacherId")
    long countDistinctStudentsByTeacherId(@Param("teacherId") Long teacherId);
    @Query("select cs.student.id from ClassStudent cs where cs.classroom.id = :classId and cs.student.id in :studentIds")
    List<Long> findStudentIdsInClass(@Param("classId") Long classId, @Param("studentIds") Collection<Long> studentIds);
    interface StudentClassPair { Long getClassId(); Long getStudentId(); }

    @Query("select cs.classroom.id as classId, cs.student.id as studentId from ClassStudent cs "
            + "where cs.classroom.id in :classIds and cs.student.id in :studentIds")
    List<StudentClassPair> findStudentClassPairs(@Param("classIds") Collection<Long> classIds,
                                               @Param("studentIds") Collection<Long> studentIds);

        @EntityGraph(attributePaths = {"student", "classroom", "classroom.teacher"})
        List<ClassStudent> findAllByClassroomId(Long classroomId);

    @Query("select cs.student.id from ClassStudent cs where cs.classroom.id = :classroomId")
    List<Long> findStudentIdsByClassroomId(@Param("classroomId") Long classroomId);

    @Modifying
    @Query(value = """
            with removed as (
                delete from class_students where class_id = :classroomId returning student_id
            )
            insert into notifications (user_id, type, title, message, reference_type, reference_id, is_read, created_at)
            select student_id, 'CLASS_REMOVED', 'Bạn đã bị xóa khỏi lớp',
                   :message, 'CLASS', :classroomId, false, CURRENT_TIMESTAMP
            from removed
            """, nativeQuery = true)
    int removeAllAndNotify(@Param("classroomId") Long classroomId, @Param("message") String message);

    @EntityGraph(attributePaths = {"classroom"})
    List<ClassStudent> findAllByStudent_Id(Long studentId);

    @EntityGraph(attributePaths = {"student", "classroom"})
    List<ClassStudent> findAllByClassroom_Teacher_Id(Long teacherId);
}
