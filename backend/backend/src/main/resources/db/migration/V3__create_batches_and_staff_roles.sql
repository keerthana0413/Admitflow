-- Create batches table
CREATE TABLE batches (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    course_id BIGINT NOT NULL REFERENCES courses(id),
    batch_name VARCHAR(100) NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_institution_batch
        UNIQUE (institution_id, batch_name, academic_year)
);

-- Create staff roles table
CREATE TABLE staff_roles (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    role_name VARCHAR(50) NOT NULL,
    description VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_institution_role
        UNIQUE (institution_id, role_name)
);