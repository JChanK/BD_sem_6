-- =====================================================
-- ОЧИСТКА ВСЕХ ТАБЛИЦ СХЕМЫ visa_center
-- =====================================================

-- Отключаем проверку внешних ключей временно
SET session_replication_role = 'replica';

-- Очистка таблиц в правильном порядке (сначала зависимые, потом основные)
TRUNCATE TABLE visa_center.application_documents RESTART IDENTITY CASCADE;
TRUNCATE TABLE visa_center.appointments RESTART IDENTITY CASCADE;
TRUNCATE TABLE visa_center.visas RESTART IDENTITY CASCADE;
TRUNCATE TABLE visa_center.visa_applications RESTART IDENTITY CASCADE;
TRUNCATE TABLE visa_center.applicant_documents RESTART IDENTITY CASCADE;
TRUNCATE TABLE visa_center.applicants RESTART IDENTITY CASCADE;
TRUNCATE TABLE visa_center.employees RESTART IDENTITY CASCADE;

-- Таблицы пользователей и ролей (если нужно очистить и их)
-- TRUNCATE TABLE visa_center.user_roles RESTART IDENTITY CASCADE;
-- TRUNCATE TABLE visa_center.users RESTART IDENTITY CASCADE;
-- TRUNCATE TABLE visa_center.role RESTART IDENTITY CASCADE;
-- TRUNCATE TABLE visa_center.schema_version RESTART IDENTITY CASCADE;

-- Включаем проверку внешних ключей обратно
SET session_replication_role = 'origin';
