package com.classmanagement.backend.service;

import com.classmanagement.backend.entity.User;
import com.classmanagement.backend.entity.enums.UserRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class StorageObjectCleanupService {
    private static final int BATCH_SIZE = 50;

    private final JdbcTemplate jdbc;
    private final StorageService storage;

    @Transactional
    public void enqueueUserFiles(User user) {
        Set<String> objectPaths = new LinkedHashSet<>();
        addPath(objectPaths, user.getAvatar());

        if (user.getRole() == UserRole.TEACHER) {
            addPaths(objectPaths, """
                    SELECT file_url FROM materials WHERE teacher_id = ?
                    UNION ALL
                    SELECT object_path FROM exam_media WHERE teacher_id = ?
                    UNION ALL
                    SELECT attachment_path FROM homework_assignments WHERE teacher_id = ?
                    UNION ALL
                    SELECT audio_path FROM homework_assignments WHERE teacher_id = ?
                    UNION ALL
                    SELECT image.object_path
                    FROM homework_submission_images image
                    JOIN homework_submissions submission ON submission.id = image.submission_id
                    JOIN homework_assignments assignment ON assignment.id = submission.assignment_id
                    WHERE assignment.teacher_id = ?
                    UNION ALL
                    SELECT file.object_path
                    FROM homework_submission_files file
                    JOIN homework_submissions submission ON submission.id = file.submission_id
                    JOIN homework_assignments assignment ON assignment.id = submission.assignment_id
                    WHERE assignment.teacher_id = ?
                    UNION ALL
                    SELECT audio.object_path
                    FROM homework_submission_audio audio
                    JOIN homework_submissions submission ON submission.id = audio.submission_id
                    JOIN homework_assignments assignment ON assignment.id = submission.assignment_id
                    WHERE assignment.teacher_id = ?
                    """, user.getId(), user.getId(), user.getId(), user.getId(),
                    user.getId(), user.getId(), user.getId());
        } else if (user.getRole() == UserRole.STUDENT) {
            addPaths(objectPaths, """
                    SELECT image.object_path
                    FROM homework_submission_images image
                    JOIN homework_submissions submission ON submission.id = image.submission_id
                    WHERE submission.student_id = ?
                    UNION ALL
                    SELECT file.object_path
                    FROM homework_submission_files file
                    JOIN homework_submissions submission ON submission.id = file.submission_id
                    WHERE submission.student_id = ?
                    UNION ALL
                    SELECT audio.object_path
                    FROM homework_submission_audio audio
                    JOIN homework_submissions submission ON submission.id = audio.submission_id
                    WHERE submission.student_id = ?
                    """, user.getId(), user.getId(), user.getId());
        }

        if (objectPaths.isEmpty()) return;

        jdbc.batchUpdate(
                """
                INSERT INTO storage_object_cleanup_jobs (object_path)
                VALUES (?)
                ON CONFLICT (object_path) DO NOTHING
                """,
                objectPaths,
                objectPaths.size(),
                (statement, objectPath) -> statement.setString(1, objectPath));
    }

    @Scheduled(fixedDelayString = "${app.storage.cleanup-delay-ms:60000}")
    public void processDueJobs() {
        List<CleanupJob> jobs = jdbc.query("""
                WITH picked AS (
                    SELECT id
                    FROM storage_object_cleanup_jobs
                    WHERE next_attempt_at <= CURRENT_TIMESTAMP
                    ORDER BY next_attempt_at, id
                    FOR UPDATE SKIP LOCKED
                    LIMIT ?
                )
                UPDATE storage_object_cleanup_jobs job
                SET next_attempt_at = CURRENT_TIMESTAMP + INTERVAL '5 minutes'
                FROM picked
                WHERE job.id = picked.id
                RETURNING job.id, job.object_path
                """,
                (result, row) -> new CleanupJob(result.getLong("id"), result.getString("object_path")),
                BATCH_SIZE);

        for (CleanupJob job : jobs) {
            try {
                storage.delete(job.objectPath());
                jdbc.update("DELETE FROM storage_object_cleanup_jobs WHERE id = ?", job.id());
            } catch (RuntimeException error) {
                jdbc.update("""
                        UPDATE storage_object_cleanup_jobs
                        SET attempts = attempts + 1,
                            next_attempt_at = CURRENT_TIMESTAMP
                                + LEAST(60, power(2, LEAST(attempts, 6))) * INTERVAL '1 minute',
                            last_error = LEFT(?, 1000)
                        WHERE id = ?
                        """, error.getMessage(), job.id());
                log.warn("Storage cleanup failed for {}; retry scheduled", job.objectPath(), error);
            }
        }
    }

    private void addPaths(Set<String> objectPaths, String sql, Object... parameters) {
        jdbc.query(sql, (RowCallbackHandler) result -> addPath(objectPaths, result.getString(1)), parameters);
    }

    private void addPath(Set<String> objectPaths, String objectPath) {
        if (objectPath != null && !objectPath.isBlank() && !StorageService.isAbsoluteUrl(objectPath)) {
            objectPaths.add(objectPath);
        }
    }

    private record CleanupJob(long id, String objectPath) {}
}
