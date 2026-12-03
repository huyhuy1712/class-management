package com.classmanagement.backend.service;

import com.classmanagement.backend.entity.User;
import com.classmanagement.backend.entity.enums.UserRole;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;

import java.sql.ResultSet;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class StorageObjectCleanupServiceTest {
    @Test
    void queuesAvatarAndStudentSubmissionFilesForCleanup() throws Exception {
        JdbcTemplate jdbc = mock(JdbcTemplate.class);
        StorageService storage = mock(StorageService.class);
        doAnswer(invocation -> {
            RowCallbackHandler callback = invocation.getArgument(1);
            for (String path : new String[] {
                    "homework/submissions/10/42/image.png",
                    "homework/submissions/10/42/answer.pdf",
                    "homework/submissions/10/42/audio.mp3"
            }) {
                ResultSet row = mock(ResultSet.class);
                org.mockito.Mockito.when(row.getString(1)).thenReturn(path);
                callback.processRow(row);
            }
            return null;
        }).when(jdbc).query(anyString(), any(RowCallbackHandler.class), any(Object[].class));

        User student = User.builder()
                .id(42L)
                .role(UserRole.STUDENT)
                .avatar("avatars/google/google-avatar-42.jpg")
                .build();

        new StorageObjectCleanupService(jdbc, storage).enqueueUserFiles(student);

        var paths = org.mockito.ArgumentCaptor.forClass(Collection.class);
        verify(jdbc).batchUpdate(anyString(), paths.capture(), anyInt(), any());
        assertTrue(paths.getValue().contains("avatars/google/google-avatar-42.jpg"));
        assertTrue(paths.getValue().contains("homework/submissions/10/42/image.png"));
        assertTrue(paths.getValue().contains("homework/submissions/10/42/answer.pdf"));
        assertTrue(paths.getValue().contains("homework/submissions/10/42/audio.mp3"));
    }
}
