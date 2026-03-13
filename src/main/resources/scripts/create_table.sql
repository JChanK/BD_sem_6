CREATE TABLE visa_center.applicants (
                                       id SERIAL PRIMARY KEY,
                                       last_name VARCHAR(100) NOT NULL,
                                       first_name VARCHAR(100) NOT NULL,
                                       middle_name VARCHAR(100),
                                       date_of_birth DATE NOT NULL,
                                       citizenship VARCHAR(100) NOT NULL,
                                       document_number VARCHAR(50) NOT NULL UNIQUE,
                                       email VARCHAR(255),
                                       telephone VARCHAR(20),
                                       CONSTRAINT chk_birth_date_reasonable
                                           CHECK (date_of_birth > '1900-01-01' AND date_of_birth < CURRENT_DATE)
);

COMMENT ON TABLE visa_center.applicants IS 'Таблица заявителей на визу (справочник)';
COMMENT ON COLUMN visa_center.applicants.citizenship IS 'Гражданство заявителя';
COMMENT ON COLUMN visa_center.applicants.document_number IS 'Серия и номер паспорта заявителя';

CREATE TABLE visa_center.employees (
                                      id SERIAL PRIMARY KEY,
                                      last_name VARCHAR(100) NOT NULL,
                                      first_name VARCHAR(100) NOT NULL,
                                      middle_name VARCHAR(100),
                                      position VARCHAR(100) NOT NULL,
                                      telephone VARCHAR(20) NOT NULL,
                                      email VARCHAR(255) NOT NULL,
                                      passport_number VARCHAR(50) NOT NULL UNIQUE,
                                      department VARCHAR(100) NOT NULL
);

COMMENT ON TABLE visa_center.employees IS 'Сотрудники визового центра (справочник)';
COMMENT ON COLUMN visa_center.employees.position IS 'Должность сотрудника';
COMMENT ON COLUMN visa_center.employees.department IS 'Отдел работы сотрудника';

CREATE TABLE visa_center.applicant_documents (
                                                id SERIAL PRIMARY KEY,
                                                invitation_available BOOLEAN DEFAULT false NOT NULL,
                                                issue_date DATE NOT NULL,
                                                validity_period INTEGER NOT NULL,
                                                mandatory BOOLEAN DEFAULT true NOT NULL,
                                                issuing_organization VARCHAR(255) NOT NULL,
                                                previous_entry BOOLEAN DEFAULT false NOT NULL,
                                                CONSTRAINT chk_validity_period_positive CHECK (validity_period > 0)
);

COMMENT ON TABLE visa_center.applicant_documents IS 'Документы, предоставленные заявителем (справочник)';

CREATE TABLE visa_center.appointments (
                                         id SERIAL PRIMARY KEY,
                                         window_number INTEGER NOT NULL,
                                         employee_notes TEXT,
                                         application_status VARCHAR(50) DEFAULT 'scheduled' NOT NULL,
                                         appointment_type VARCHAR(50) NOT NULL,
                                         appointment_date DATE NOT NULL,
                                         appointment_time TIME NOT NULL,
                                         employee_id INTEGER NOT NULL,
                                         applicant_id INTEGER NOT NULL,
                                         CONSTRAINT chk_window_number_positive CHECK (window_number > 0),
                                         CONSTRAINT fk_appointments_employee
                                             FOREIGN KEY (employee_id) REFERENCES visa_center.employees(id)
                                                 ON UPDATE CASCADE ON DELETE RESTRICT,
                                         CONSTRAINT fk_appointments_applicant
                                             FOREIGN KEY (applicant_id) REFERENCES visa_center.applicants(id)
                                                 ON UPDATE CASCADE ON DELETE RESTRICT
);

COMMENT ON TABLE visa_center.appointments IS 'Записи на приём в визовом центре (ОСНОВНАЯ ТАБЛИЦА)';

CREATE TABLE visa_center.visa_applications (
                                              id SERIAL PRIMARY KEY,
                                              application_date DATE DEFAULT CURRENT_DATE NOT NULL,
                                              visa_type VARCHAR(50) NOT NULL,
                                              application_status VARCHAR(50) DEFAULT 'pending' NOT NULL,
                                              consular_fee NUMERIC(10,2) DEFAULT 0.00 NOT NULL,
                                              application_number VARCHAR(50) NOT NULL UNIQUE,
                                              payment_status VARCHAR(20) DEFAULT 'unpaid' NOT NULL,
                                              employee_id INTEGER NOT NULL,
                                              applicant_id INTEGER NOT NULL,
                                              CONSTRAINT chk_consular_fee_positive CHECK (consular_fee >= 0),
                                              CONSTRAINT fk_visa_applications_employee
                                                  FOREIGN KEY (employee_id) REFERENCES visa_center.employees(id)
                                                      ON UPDATE CASCADE ON DELETE RESTRICT,
                                              CONSTRAINT fk_visa_applications_applicant
                                                  FOREIGN KEY (applicant_id) REFERENCES visa_center.applicants(id)
                                                      ON UPDATE CASCADE ON DELETE RESTRICT
);

CREATE TABLE visa_center.visas (
                                  id SERIAL PRIMARY KEY,
                                  number VARCHAR(50) NOT NULL UNIQUE,
                                  issue_date DATE NOT NULL,
                                  expiry_date DATE NOT NULL,
                                  purpose_of_issue VARCHAR(255) NOT NULL,
                                  number_of_entries INTEGER DEFAULT 1 NOT NULL,
                                  type VARCHAR(50) NOT NULL,
                                  input_application_id INTEGER NOT NULL,
                                  CONSTRAINT chk_expiry_after_issue CHECK (expiry_date > issue_date),
                                  CONSTRAINT fk_visas_application
                                      FOREIGN KEY (input_application_id) REFERENCES visa_center.visa_applications(id)
                                          ON UPDATE CASCADE ON DELETE RESTRICT
);

CREATE TABLE visa_center.application_documents (
                                                  id SERIAL PRIMARY KEY,
                                                  k1 INTEGER NOT NULL,
                                                  k2 INTEGER NOT NULL,
                                                  CONSTRAINT unique_application_document UNIQUE (k1, k2),
                                                  CONSTRAINT fk_application_documents_application
                                                      FOREIGN KEY (k1) REFERENCES visa_center.visa_applications(id)
                                                          ON UPDATE CASCADE ON DELETE CASCADE,
                                                  CONSTRAINT fk_application_documents_document
                                                      FOREIGN KEY (k2) REFERENCES visa_center.applicant_documents(id)
                                                          ON UPDATE CASCADE ON DELETE CASCADE
);
