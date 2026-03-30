CREATE SCHEMA IF NOT EXISTS employee;

CREATE TABLE IF NOT EXISTS employee.employee
(
    id BIGSERIAL PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    middle_name VARCHAR(100),

    corporate_email VARCHAR(50),
    phone VARCHAR(50),
    phone_verified BOOLEAN NOT NULL DEFAULT FALSE,

    source VARCHAR(30) NOT NULL DEFAULT 'MANUAL',
    work_format VARCHAR(20) NOT NULL DEFAULT 'UNDEFINED',

    hire_date DATE,
    termination_date DATE,

    activity_status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    manager_id BIGINT,

    department_id BIGINT,
    team_id BIGINT,
    position_id BIGINT,

    salary_amount NUMERIC(14, 2),

    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_employee_manager
        FOREIGN KEY (manager_id)
            REFERENCES employee.employee (id)
);

CREATE INDEX IF NOT EXISTS ix_employee_last_name
    ON employee.employee (last_name);

CREATE INDEX IF NOT EXISTS ix_employee_department_id
    ON employee.employee (department_id);