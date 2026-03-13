-- Наполнение таблицы документов (справочник)
INSERT INTO visa_center.applicant_documents
(invitation_available, issue_date, validity_period, mandatory, issuing_organization, previous_entry)
VALUES
    (true, '2024-01-15', 90, true, 'МВД России', false),
    (false, '2023-05-20', 180, true, 'Паспортный стол', true),
    (true, '2024-02-10', 365, false, 'Работодатель', false);

-- Добавление заявителей (справочник)
INSERT INTO visa_center.applicants
(last_name, first_name, middle_name, date_of_birth, citizenship, document_number, email, telephone)
VALUES
    ('Иванов', 'Иван', 'Иванович', '1990-01-15', 'РФ', '4517 123456', 'ivanov@mail.ru', '+7 (999) 123-45-67'),
    ('Петров', 'Петр', 'Петрович', '1985-05-20', 'РФ', '4518 654321', 'petrov@mail.ru', '+7 (999) 765-43-21'),
    ('Сидорова', 'Анна', 'Сергеевна', '1995-03-10', 'РФ', '4519 987654', 'sidorova@mail.ru', '+7 (999) 555-66-77');

-- Добавление сотрудников (справочник)
INSERT INTO visa_center.employees
(last_name, first_name, middle_name, position, telephone, email, passport_number, department)
VALUES
    ('Смирнов', 'Алексей', 'Викторович', 'Специалист', '+7 (495) 111-22-33', 'smirnov@visacenter.ru', '4520 111222', 'Визовый отдел'),
    ('Кузнецова', 'Елена', 'Дмитриевна', 'Старший специалист', '+7 (495) 444-55-66', 'kuznetsova@visacenter.ru', '4521 333444', 'Визовый отдел');