CREATE TABLE users (
                       id UUID PRIMARY KEY,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password_hash VARCHAR(255) NOT NULL
);

CREATE TABLE processing_log (
                                id UUID PRIMARY KEY,
                                user_id UUID NOT NULL,
                                input_text TEXT NOT NULL,
                                output_text TEXT NOT NULL,
                                created_at TIMESTAMP NOT NULL,

                                CONSTRAINT fk_processing_log_user
                                    FOREIGN KEY (user_id)
                                        REFERENCES users(id)
                                        ON DELETE CASCADE
);