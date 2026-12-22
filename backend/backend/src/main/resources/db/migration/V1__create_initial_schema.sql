-- V1: Initial AdmitFlow database schema

CREATE TABLE institutions (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    code VARCHAR(50) NOT NULL UNIQUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE applicants (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100),
    date_of_birth DATE NOT NULL,
    email VARCHAR(255),
    phone VARCHAR(20),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE courses (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    course_name VARCHAR(200) NOT NULL,
    course_code VARCHAR(50) NOT NULL,
    total_seats INTEGER NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (institution_id, course_code)
);

CREATE TABLE applications (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    applicant_id BIGINT NOT NULL REFERENCES applicants(id),
    course_id BIGINT NOT NULL REFERENCES courses(id),
    admission_route VARCHAR(30) NOT NULL,
    application_status VARCHAR(30) NOT NULL DEFAULT 'SUBMITTED',
    mathematics_marks NUMERIC(5,2),
    total_marks NUMERIC(5,2),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (applicant_id, admission_route)
);

CREATE TABLE documents (
    id BIGSERIAL PRIMARY KEY,
    application_id BIGINT NOT NULL REFERENCES applications(id),
    document_type VARCHAR(100) NOT NULL,
    document_status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    verified_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE admission_rounds (
    id BIGSERIAL PRIMARY KEY,
    institution_id BIGINT NOT NULL REFERENCES institutions(id),
    course_id BIGINT NOT NULL REFERENCES courses(id),
    round_number INTEGER NOT NULL,
    round_status VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (institution_id, course_id, round_number)
);

CREATE TABLE allotments (
    id BIGSERIAL PRIMARY KEY,
    application_id BIGINT NOT NULL REFERENCES applications(id),
    round_id BIGINT NOT NULL REFERENCES admission_rounds(id),
    allotted_category VARCHAR(30),
    allotment_status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    acceptance_deadline TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (application_id, round_id)
);

CREATE INDEX idx_applicants_institution
ON applicants(institution_id);

CREATE INDEX idx_applications_institution
ON applications(institution_id);

CREATE INDEX idx_applications_status
ON applications(application_status);

CREATE INDEX idx_documents_application
ON documents(application_id);

CREATE INDEX idx_allotments_round
ON allotments(round_id);