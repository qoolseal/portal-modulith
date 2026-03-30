CREATE SCHEMA IF NOT EXISTS identity;

CREATE TABLE IF NOT EXISTS identity.user_account
(
    id BIGSERIAL PRIMARY KEY,

    provider VARCHAR(30) NOT NULL,
    subject VARCHAR(128) NOT NULL,

    employee_id BIGINT NOT NULL,

    username VARCHAR(255),
    email VARCHAR(255),

    enabled BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_user_account_provider_subject
        UNIQUE (provider, subject),

    CONSTRAINT uq_user_account_employee_id
        UNIQUE (employee_id),

    CONSTRAINT fk_user_account_employee
        FOREIGN KEY (employee_id)
            REFERENCES employee.employee (id)
);

CREATE INDEX IF NOT EXISTS ix_user_account_subject
    ON identity.user_account (subject);

CREATE INDEX IF NOT EXISTS ix_user_account_email
    ON identity.user_account (email);