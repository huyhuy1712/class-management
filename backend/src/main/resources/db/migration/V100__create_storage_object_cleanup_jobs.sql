CREATE TABLE storage_object_cleanup_jobs (
    id BIGSERIAL PRIMARY KEY,
    object_path TEXT NOT NULL UNIQUE,
    attempts INTEGER NOT NULL DEFAULT 0 CHECK (attempts >= 0),
    next_attempt_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_error TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_storage_object_cleanup_jobs_due
    ON storage_object_cleanup_jobs (next_attempt_at, id);
