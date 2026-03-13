-- =====================================================
-- ИСПРАВЛЕННЫЙ СКРИПТ НАПОЛНЕНИЯ ДАННЫМИ (ПОЛНАЯ ВЕРСИЯ)
-- =====================================================

-- =====================================================
-- 1. ЗАПОЛНЕНИЕ ТАБЛИЦЫ ДОКУМЕНТОВ (applicant_documents) - 50 записей
-- =====================================================
WITH orgs AS (
    SELECT unnest(ARRAY[
        'МВД Республики Беларусь',
        'МИД Республики Беларусь',
        'Паспортный стол №1 г. Минск',
        'Паспортный стол №2 г. Минск',
        'Паспортный стол г. Брест',
        'Паспортный стол г. Гродно',
        'Паспортный стол г. Гомель',
        'Паспортный стол г. Витебск',
        'Паспортный стол г. Могилев',
        'Консульство Республики Беларусь в РФ',
        'Посольство Республики Беларусь в Польше',
        'Посольство Республики Беларусь в Литве',
        'Консульский отдел в г. Варшава',
        'Отдел виз и регистрации',
        'Центр документации г. Минск',
        'УВД Минского облисполкома',
        'УВД Брестского облисполкома',
        'УВД Гродненского облисполкома',
        'Управление миграции',
        'Департамент гражданства и миграции'
        ]) AS org
)
INSERT INTO visa_center.applicant_documents
(invitation_available, issue_date, validity_period, mandatory, issuing_organization, previous_entry)
SELECT
    random() < 0.25,
    '2019-01-01'::DATE + (random() * 2555 || ' days')::INTERVAL,
    CASE (random() * 4)::INT
        WHEN 0 THEN 30
        WHEN 1 THEN 90
        WHEN 2 THEN 180
        WHEN 3 THEN 365
        ELSE 730
        END,
    random() < 0.7,
    org,
    random() < 0.35
FROM orgs, generate_series(1, 3)
LIMIT 50;

-- =====================================================
-- 2. ЗАПОЛНЕНИЕ ТАБЛИЦЫ ЗАЯВИТЕЛЕЙ (applicants) - 300 записей
-- =====================================================
DO $$
    DECLARE
        i INTEGER;
        v_last_name TEXT;
        v_first_name TEXT;
        v_middle_name TEXT;
        v_birth_date DATE;
        v_citizenship TEXT;
        v_doc_number TEXT;
        v_email TEXT;
        v_phone TEXT;
        v_is_male BOOLEAN;
        v_name_idx INT;
        v_domain TEXT;

        first_names_male TEXT[] := ARRAY['Иван', 'Петр', 'Андрей', 'Дмитрий', 'Сергей', 'Алексей',
            'Михаил', 'Владимир', 'Николай', 'Александр', 'Павел', 'Артем',
            'Максим', 'Егор', 'Кирилл', 'Виктор', 'Олег', 'Юрий', 'Василий',
            'Геннадий', 'Валентин', 'Вячеслав', 'Роман', 'Станислав', 'Денис',
            'Игорь', 'Леонид', 'Григорий', 'Борис', 'Евгений'];

        first_names_female TEXT[] := ARRAY['Елена', 'Ольга', 'Татьяна', 'Наталья', 'Ирина',
            'Анна', 'Мария', 'Светлана', 'Екатерина', 'Юлия', 'Александра',
            'Полина', 'Дарья', 'Ксения', 'Валентина', 'Галина', 'Людмила',
            'Надежда', 'Виктория', 'Анастасия', 'София', 'Алина', 'Вероника',
            'Валерия', 'Маргарита', 'Таисия', 'Ульяна', 'Яна', 'Милана', 'Зоя'];

        last_names_male TEXT[] := ARRAY['Иванов', 'Петров', 'Сидоров', 'Смирнов', 'Кузнецов',
            'Попов', 'Васильев', 'Павлов', 'Семенов', 'Голубев', 'Козлов',
            'Морозов', 'Волков', 'Зайцев', 'Соловьев', 'Новиков', 'Федоров',
            'Михайлов', 'Белов', 'Ковалев', 'Алексеев', 'Лебедев', 'Степанов',
            'Яковлев', 'Сорокин', 'Макаров', 'Никитин', 'Андреев', 'Егоров',
            'Тимофеев'];

        last_names_female TEXT[] := ARRAY['Иванова', 'Петрова', 'Сидорова', 'Смирнова', 'Кузнецова',
            'Попова', 'Васильева', 'Павлова', 'Семенова', 'Голубева', 'Козлова',
            'Морозова', 'Волкова', 'Зайцева', 'Соловьева', 'Новикова', 'Федорова',
            'Михайлова', 'Белова', 'Ковалева', 'Алексеева', 'Лебедева', 'Степанова',
            'Яковлева', 'Сорокина', 'Макарова', 'Никитина', 'Андреева', 'Егорова',
            'Тимофеева'];

        middle_names_male TEXT[] := ARRAY['Иванович', 'Петрович', 'Андреевич', 'Дмитриевич',
            'Сергеевич', 'Алексеевич', 'Михайлович', 'Владимирович',
            'Николаевич', 'Александрович', 'Павлович', 'Артемович',
            'Максимович', 'Егорович', 'Кириллович', 'Викторович',
            'Олегович', 'Юрьевич', 'Васильевич', 'Геннадьевич'];

        middle_names_female TEXT[] := ARRAY['Ивановна', 'Петровна', 'Андреевна', 'Дмитриевна',
            'Сергеевна', 'Алексеевна', 'Михайловна', 'Владимировна',
            'Николаевна', 'Александровна', 'Павловна', 'Артемовна',
            'Максимовна', 'Егоровна', 'Кирилловна', 'Викторовна',
            'Олеговна', 'Юрьевна', 'Васильевна', 'Геннадьевна'];

        citizenships TEXT[] := ARRAY[
            'Республика Беларусь',
            'Российская Федерация',
            'Республика Казахстан',
            'Республика Армения',
            'Республика Узбекистан',
            'Кыргызская Республика',
            'Республика Таджикистан',
            'Республика Молдова',
            'Грузия',
            'Азербайджанская Республика',
            'Украина',
            'Туркменистан',
            'Латвийская Республика',
            'Литовская Республика',
            'Республика Польша'
            ];

        domains TEXT[] := ARRAY['gmail.com', 'yahoo.com', 'outlook.com', 'hotmail.com', 'icloud.com', 'mail.com'];

    BEGIN
        FOR i IN 1..300 LOOP
                -- Пол: примерно 50/50
                v_is_male := random() < 0.5;

                -- Выбираем гражданство с распределением: 50% Беларусь
                IF i <= 150 THEN
                    v_citizenship := 'Республика Беларусь';
                ELSE
                    v_citizenship := citizenships[11 + ((i-151) % 5)];
                END IF;

                -- Выбираем домен (только латиница)
                v_domain := domains[1 + (random() * (array_length(domains, 1) - 1))];

                -- Для Беларуси - белорусские данные
                IF v_citizenship = 'Республика Беларусь' THEN
                    IF v_is_male THEN
                        v_name_idx := 1 + ((i * 7) % array_length(first_names_male, 1));
                        v_last_name := last_names_male[1 + ((i * 13) % array_length(last_names_male, 1))];
                        v_first_name := first_names_male[v_name_idx];
                        IF random() < 0.8 THEN
                            v_middle_name := middle_names_male[1 + ((i * 17) % array_length(middle_names_male, 1))];
                        ELSE
                            v_middle_name := NULL;
                        END IF;
                        v_doc_number := 'MP' || LPAD((i * 123)::TEXT, 7, '0');
                        IF random() < 0.6 THEN
                            v_phone := '+37529' || LPAD((i * 234)::TEXT, 7, '0');
                        ELSE
                            v_phone := '+37544' || LPAD((i * 345)::TEXT, 7, '0');
                        END IF;
                    ELSE
                        v_name_idx := 1 + ((i * 11) % array_length(first_names_female, 1));
                        v_last_name := last_names_female[1 + ((i * 19) % array_length(last_names_female, 1))];
                        v_first_name := first_names_female[v_name_idx];
                        IF random() < 0.8 THEN
                            v_middle_name := middle_names_female[1 + ((i * 23) % array_length(middle_names_female, 1))];
                        ELSE
                            v_middle_name := NULL;
                        END IF;
                        v_doc_number := 'MP' || LPAD((i * 456)::TEXT, 7, '0');
                        IF random() < 0.6 THEN
                            v_phone := '+37529' || LPAD((i * 567)::TEXT, 7, '0');
                        ELSE
                            v_phone := '+37544' || LPAD((i * 678)::TEXT, 7, '0');
                        END IF;
                    END IF;
                ELSE
                    -- Другие гражданства
                    IF v_is_male THEN
                        v_name_idx := 1 + ((i * 31) % array_length(first_names_male, 1));
                        v_last_name := last_names_male[1 + ((i * 37) % array_length(last_names_male, 1))];
                        v_first_name := first_names_male[v_name_idx];
                        v_middle_name := NULL;
                        v_doc_number := CHR(65 + (i % 26)) || CHR(65 + ((i+5) % 26)) || LPAD((i * 789)::TEXT, 7, '0');
                        v_phone := '+' || (10 + (i % 90))::TEXT || LPAD((i * 891)::TEXT, 9, '0');
                    ELSE
                        v_name_idx := 1 + ((i * 41) % array_length(first_names_female, 1));
                        v_last_name := last_names_female[1 + ((i * 43) % array_length(last_names_female, 1))];
                        v_first_name := first_names_female[v_name_idx];
                        v_middle_name := NULL;
                        v_doc_number := CHR(65 + ((i+3) % 26)) || CHR(65 + ((i+7) % 26)) || LPAD((i * 912)::TEXT, 7, '0');
                        v_phone := '+' || (20 + (i % 80))::TEXT || LPAD((i * 1011)::TEXT, 9, '0');
                    END IF;
                END IF;

                -- Дата рождения: от 1950 до 2005
                v_birth_date := '1950-01-01'::DATE + (random() * 20000 || ' days')::INTERVAL;

                -- Email только на латинице
                v_email := LOWER(
                        TRANSLATE(v_first_name, 'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя',
                                  'ABVGDEYOZIJKLMNOPRSTUFHCCHSHSHHYYEYUAabvgdeyozijklmnoprstufhcchshshhyyeyua')
                            || '.' ||
                        TRANSLATE(v_last_name, 'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя',
                                  'ABVGDEYOZIJKLMNOPRSTUFHCCHSHSHHYYEYUAabvgdeyozijklmnoprstufhcchshshhyyeyua')
                            || i || '@' || v_domain
                           );

                -- Очищаем от возможных двойных точек
                v_email := REPLACE(v_email, '..', '.');

                INSERT INTO visa_center.applicants
                (last_name, first_name, middle_name, date_of_birth, citizenship, document_number, email, telephone)
                VALUES (v_last_name, v_first_name, v_middle_name, v_birth_date, v_citizenship, v_doc_number, v_email, v_phone);
            END LOOP;
    END $$;

-- =====================================================
-- 3. ЗАПОЛНЕНИЕ ТАБЛИЦЫ СОТРУДНИКОВ (employees) - 30 записей
-- =====================================================
DO $$
    DECLARE
        i INTEGER;
        v_last_name TEXT;
        v_first_name TEXT;
        v_middle_name TEXT;
        v_position TEXT;
        v_telephone TEXT;
        v_email TEXT;
        v_passport_number TEXT;
        v_department TEXT;

        first_names TEXT[] := ARRAY['Иван', 'Петр', 'Андрей', 'Дмитрий', 'Сергей',
            'Алексей', 'Михаил', 'Владимир', 'Николай', 'Александр',
            'Павел', 'Артем', 'Максим', 'Егор', 'Кирилл',
            'Елена', 'Ольга', 'Татьяна', 'Наталья', 'Ирина',
            'Анна', 'Мария', 'Светлана', 'Екатерина', 'Юлия',
            'Александра', 'Полина', 'Дарья', 'Ксения', 'Виктория'];

        last_names_male TEXT[] := ARRAY['Иванов', 'Петров', 'Сидоров', 'Смирнов', 'Кузнецов',
            'Попов', 'Васильев', 'Павлов', 'Семенов', 'Голубев',
            'Козлов', 'Морозов', 'Волков', 'Зайцев', 'Соловьев'];

        last_names_female TEXT[] := ARRAY['Иванова', 'Петрова', 'Сидорова', 'Смирнова', 'Кузнецова',
            'Попова', 'Васильева', 'Павлова', 'Семенова', 'Голубева',
            'Козлова', 'Морозова', 'Волкова', 'Зайцева', 'Соловьева'];

        positions TEXT[] := ARRAY['Специалист', 'Старший специалист', 'Ведущий специалист',
            'Главный специалист', 'Начальник отдела', 'Заместитель начальника',
            'Консультант', 'Эксперт', 'Инспектор', 'Старший инспектор',
            'Начальник сектора', 'Заведующий отделом', 'Консул', 'Вице-консул',
            'Помощник консула', 'Референт', 'Делопроизводитель', 'Архивариус',
            'Секретарь', 'Администратор'];

        departments TEXT[] := ARRAY['Визовый отдел', 'Паспортный отдел', 'Отдел регистрации',
            'Отдел гражданства', 'Консульский отдел', 'Отдел документирования',
            'Правовой отдел', 'Отдел визовой поддержки', 'Отдел приема граждан',
            'Канцелярия'];

        domains TEXT[] := ARRAY['mfa.gov.by', 'consul.gov.by', 'visa-center.by', 'mvd.gov.by'];

        v_is_male BOOLEAN;
        v_first_name_lat TEXT;
        v_last_name_lat TEXT;
    BEGIN
        FOR i IN 1..30 LOOP
                v_is_male := random() < 0.5;

                IF v_is_male THEN
                    v_last_name := last_names_male[1 + ((i * 17) % array_length(last_names_male, 1))];
                    v_middle_name := CASE WHEN random() < 0.6
                                              THEN first_names[1 + ((i * 23) % 15)] || 'ович'
                                          ELSE NULL
                        END;
                ELSE
                    v_last_name := last_names_female[1 + ((i * 19) % array_length(last_names_female, 1))];
                    v_middle_name := CASE WHEN random() < 0.6
                                              THEN first_names[1 + ((i * 29) % 15)] || 'овна'
                                          ELSE NULL
                        END;
                END IF;

                v_first_name := first_names[1 + ((i * 31) % array_length(first_names, 1))];
                v_position := positions[1 + ((i * 37) % array_length(positions, 1))];

                -- Только +37529 или +37544
                IF random() < 0.7 THEN
                    v_telephone := '+37529' || LPAD((i * 11111)::TEXT, 7, '0');
                ELSE
                    v_telephone := '+37544' || LPAD((i * 22222)::TEXT, 7, '0');
                END IF;

                -- Транслитерация для email
                v_first_name_lat := TRANSLATE(v_first_name,
                                              'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя',
                                              'ABVGDEYOZIJKLMNOPRSTUFHCCHSHSHHYYEYUAabvgdeyozijklmnoprstufhcchshshhyyeyua');
                v_last_name_lat := TRANSLATE(v_last_name,
                                             'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя',
                                             'ABVGDEYOZIJKLMNOPRSTUFHCCHSHSHHYYEYUAabvgdeyozijklmnoprstufhcchshshhyyeyua');

                v_email := LOWER(v_first_name_lat || '.' || v_last_name_lat || '@' ||
                                 domains[1 + (random() * (array_length(domains, 1) - 1))]);
                v_email := REPLACE(v_email, '..', '.');

                v_passport_number := 'MP' || LPAD((i * 333)::TEXT, 7, '0');
                v_department := departments[1 + ((i * 43) % array_length(departments, 1))];

                INSERT INTO visa_center.employees
                (last_name, first_name, middle_name, position, telephone, email, passport_number, department)
                VALUES (v_last_name, v_first_name, v_middle_name, v_position, v_telephone, v_email, v_passport_number, v_department);
            END LOOP;
    END $$;

-- =====================================================
-- 4. ЗАПОЛНЕНИЕ ТАБЛИЦЫ ВИЗОВЫХ ЗАЯВОК (visa_applications) - 400 записей
-- =====================================================
DO $$
    DECLARE
        i INTEGER;
        v_visa_type TEXT;
        v_status TEXT;
        v_payment_status TEXT;
        v_application_number TEXT;
        v_employee_id INTEGER;
        v_applicant_id INTEGER;
        v_consular_fee NUMERIC;

        visa_types TEXT[] := ARRAY['Туристическая', 'Деловая', 'Рабочая', 'Студенческая',
            'Гостевая', 'Транзитная', 'Частная', 'Дипломатическая',
            'Служебная', 'Гуманитарная', 'Мультивиза', 'Краткосрочная',
            'Долгосрочная', 'Однократная', 'Двукратная'];

        statuses TEXT[] := ARRAY['pending', 'approved', 'rejected', 'in_progress',
            'documents_check', 'payment_check', 'completed', 'cancelled',
            'on_hold', 'returned', 'processing', 'ready'];

        payment_statuses TEXT[] := ARRAY['unpaid', 'paid', 'refunded', 'pending', 'overdue'];

        applicant_ids INTEGER[];
        employee_ids INTEGER[];
    BEGIN
        -- Собираем ID заявителей и сотрудников
        SELECT ARRAY(SELECT id FROM visa_center.applicants ORDER BY id) INTO applicant_ids;
        SELECT ARRAY(SELECT id FROM visa_center.employees ORDER BY id) INTO employee_ids;

        FOR i IN 1..400 LOOP
                -- Выбираем случайного заявителя и сотрудника
                v_applicant_id := applicant_ids[1 + (random() * (array_length(applicant_ids, 1) - 1))];
                v_employee_id := employee_ids[1 + (random() * (array_length(employee_ids, 1) - 1))];

                v_visa_type := visa_types[1 + ((i * 53) % array_length(visa_types, 1))];
                v_status := statuses[1 + ((i * 59) % array_length(statuses, 1))];
                v_payment_status := payment_statuses[1 + ((i * 61) % array_length(payment_statuses, 1))];
                v_application_number := 'VISA-' || TO_CHAR(CURRENT_DATE - (random() * 730 || ' days')::INTERVAL, 'YYYYMM') ||
                                        '-' || LPAD(i::TEXT, 4, '0');

                -- Консульский сбор в евро (от 20 до 800 евро)
                v_consular_fee := ROUND((20 + random() * 780)::NUMERIC, 2);

                INSERT INTO visa_center.visa_applications
                (application_date, visa_type, application_status, consular_fee,
                 application_number, payment_status, employee_id, applicant_id)
                VALUES (
                                   CURRENT_DATE - (random() * 1095 || ' days')::INTERVAL,
                                   v_visa_type,
                                   v_status,
                                   v_consular_fee,
                                   v_application_number,
                                   v_payment_status,
                                   v_employee_id,
                                   v_applicant_id
                       );
            END LOOP;
    END $$;

-- =====================================================
-- 5. ЗАПОЛНЕНИЕ ТАБЛИЦЫ ВИЗ (visas) - 250 записей
-- =====================================================
DO $$
    DECLARE
        i INTEGER;
        v_number TEXT;
        v_issue_date DATE;
        v_expiry_date DATE;
        v_purpose TEXT;
        v_entries INTEGER;
        v_type TEXT;
        v_application_id INTEGER;

        purposes TEXT[] := ARRAY['Туризм', 'Бизнес-визит', 'Работа по контракту',
            'Обучение в вузе', 'Посещение родственников', 'Транзитный проезд',
            'Лечение', 'Участие в конференции', 'Спортивные соревнования',
            'Культурный обмен', 'Журналистская деятельность', 'Религиозная деятельность',
            'Воссоединение семьи', 'Постоянное проживание', 'Волонтерская деятельность'];

        app_ids INTEGER[];
        app_record RECORD;
    BEGIN
        -- Собираем ID одобренных заявок
        SELECT ARRAY(SELECT id FROM visa_center.visa_applications
                     WHERE application_status IN ('approved', 'completed')
                     ORDER BY random()
                     LIMIT 250) INTO app_ids;

        i := 1;
        FOREACH v_application_id IN ARRAY app_ids LOOP
                -- Получаем тип визы из заявки
                SELECT visa_type INTO v_type
                FROM visa_center.visa_applications
                WHERE id = v_application_id;

                v_issue_date := CURRENT_DATE - (random() * 365 || ' days')::INTERVAL;
                v_expiry_date := v_issue_date + (30 + random() * 335)::INT;

                v_number := CASE (random() * 3)::INT
                                WHEN 0 THEN 'BY' || LPAD((i * 1234)::TEXT, 7, '0')
                                WHEN 1 THEN 'AB' || LPAD((i * 2345)::TEXT, 7, '0')
                                WHEN 2 THEN 'CD' || LPAD((i * 3456)::TEXT, 7, '0')
                                ELSE 'EF' || LPAD((i * 4567)::TEXT, 7, '0')
                    END;

                v_purpose := purposes[1 + ((i * 67) % array_length(purposes, 1))];

                v_entries := CASE
                                 WHEN random() < 0.4 THEN 1
                                 WHEN random() < 0.7 THEN 2
                                 ELSE 999
                    END;

                INSERT INTO visa_center.visas
                (number, issue_date, expiry_date, purpose_of_issue,
                 number_of_entries, type, input_application_id)
                VALUES (
                           v_number,
                           v_issue_date,
                           v_expiry_date,
                           v_purpose,
                           v_entries,
                           v_type,
                           v_application_id
                       );

                i := i + 1;
            END LOOP;
    END $$;

-- =====================================================
-- 6. ЗАПОЛНЕНИЕ СВЯЗУЮЩЕЙ ТАБЛИЦЫ (application_documents) - 400 связей
-- =====================================================
DO $$
    DECLARE
        i INTEGER;
        v_va_id INTEGER;
        v_doc_id INTEGER;
        v_attempts INTEGER;

        visa_app_ids INTEGER[];
        doc_ids INTEGER[];
    BEGIN
        -- Собираем ID заявок и документов
        SELECT ARRAY(SELECT id FROM visa_center.visa_applications ORDER BY id) INTO visa_app_ids;
        SELECT ARRAY(SELECT id FROM visa_center.applicant_documents ORDER BY id) INTO doc_ids;

        FOR i IN 1..400 LOOP
                v_attempts := 0;
                LOOP
                    -- Выбираем случайные ID
                    v_va_id := visa_app_ids[1 + (random() * (array_length(visa_app_ids, 1) - 1))];
                    v_doc_id := doc_ids[1 + (random() * (array_length(doc_ids, 1) - 1))];

                    -- Проверяем уникальность
                    IF NOT EXISTS (
                        SELECT 1 FROM visa_center.application_documents
                        WHERE k1 = v_va_id AND k2 = v_doc_id
                    ) THEN
                        INSERT INTO visa_center.application_documents (k1, k2)
                        VALUES (v_va_id, v_doc_id);
                        EXIT;
                    END IF;

                    v_attempts := v_attempts + 1;
                    EXIT WHEN v_attempts > 50;
                END LOOP;
            END LOOP;
    END $$;

-- =====================================================
-- 7. ЗАПОЛНЕНИЕ ТАБЛИЦЫ ЗАПИСЕЙ НА ПРИЁМ (appointments) - 300 записей
-- =====================================================
DO $$
    DECLARE
        i INTEGER;
        v_window_number INTEGER;
        v_employee_notes TEXT;
        v_status TEXT;
        v_appointment_type TEXT;
        v_appointment_date DATE;
        v_appointment_time TIME;
        v_employee_id INTEGER;
        v_applicant_id INTEGER;

        appointment_types TEXT[] := ARRAY['Первичная подача', 'Проверка документов',
            'Консультация', 'Выдача визы', 'Повторная подача', 'Собеседование',
            'Фотосъемка', 'Дактилоскопия', 'Оплата пошлины', 'Получение паспорта',
            'Продление визы', 'Восстановление визы', 'Аннулирование визы',
            'Экспресс-подача', 'Коллективная подача'];

        statuses TEXT[] := ARRAY['scheduled', 'completed', 'cancelled', 'in_progress',
            'no_show', 'rescheduled', 'waiting', 'processing'];

        notes TEXT[] := ARRAY['Требуется дополнительная проверка',
            'Документы неполные',
            'Необходим перевод документов',
            'Заявитель опоздал',
            'Рекомендовано повторное собеседование',
            'Все документы в порядке',
            'Требуется оплата пошлины',
            'Фото не соответствует требованиям',
            'Паспорт просрочен',
            'Нет подтверждения бронирования',
            'Отсутствует страховка',
            'Неполный пакет документов',
            'Требуется справка с работы',
            'Необходимо приглашение',
            'Проблемы с оплатой',
            'Технические неполадки',
            'Перенесено по просьбе заявителя',
            'Отказ в обслуживании',
            'Успешно обработано',
            'Ожидает решения'];

        applicant_ids INTEGER[];
        employee_ids INTEGER[];
    BEGIN
        -- Собираем ID заявителей и сотрудников
        SELECT ARRAY(SELECT id FROM visa_center.applicants ORDER BY id) INTO applicant_ids;
        SELECT ARRAY(SELECT id FROM visa_center.employees ORDER BY id) INTO employee_ids;

        FOR i IN 1..300 LOOP
                v_applicant_id := applicant_ids[1 + (random() * (array_length(applicant_ids, 1) - 1))];
                v_employee_id := employee_ids[1 + (random() * (array_length(employee_ids, 1) - 1))];

                v_window_number := 1 + ((i * 71) % 8);

                v_employee_notes := CASE WHEN random() < 0.45
                                             THEN notes[1 + ((i * 73) % array_length(notes, 1))]
                                         ELSE NULL
                    END;

                v_status := statuses[1 + ((i * 79) % array_length(statuses, 1))];
                v_appointment_type := appointment_types[1 + ((i * 83) % array_length(appointment_types, 1))];
                v_appointment_date := CURRENT_DATE - 30 + ((i * 89) % 120 || ' days')::INTERVAL;
                v_appointment_time := (TIME '09:00:00' + (((i * 97) % 9) || ' hours')::INTERVAL)::TIME;

                INSERT INTO visa_center.appointments
                (window_number, employee_notes, application_status, appointment_type,
                 appointment_date, appointment_time, employee_id, applicant_id)
                VALUES (
                           v_window_number,
                           v_employee_notes,
                           v_status,
                           v_appointment_type,
                           v_appointment_date,
                           v_appointment_time,
                           v_employee_id,
                           v_applicant_id
                       );
            END LOOP;
    END $$;
