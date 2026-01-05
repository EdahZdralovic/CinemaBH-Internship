CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE seat_sessions (
                               id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                               user_id BIGINT NOT NULL,
                               projection_id BIGINT NOT NULL,

                               created_at TIMESTAMP NOT NULL DEFAULT now(),
                               expires_at TIMESTAMP NOT NULL,

                               CONSTRAINT fk_seat_sessions_user
                                   FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,

                               CONSTRAINT fk_seat_sessions_projection
                                   FOREIGN KEY (projection_id) REFERENCES projections(id) ON DELETE CASCADE
);


CREATE INDEX idx_seat_sessions_user_projection
    ON seat_sessions(user_id, projection_id);

CREATE INDEX idx_seat_sessions_expires_at
    ON seat_sessions(expires_at);

ALTER TABLE seat_sessions
    ADD CONSTRAINT uq_seat_sessions_user_projection UNIQUE (user_id, projection_id);

ALTER TABLE bookings
    ADD COLUMN seat_session_id UUID;

ALTER TABLE bookings
    ADD CONSTRAINT fk_bookings_seat_session
        FOREIGN KEY (seat_session_id)
            REFERENCES seat_sessions(id)
            ON DELETE SET NULL;