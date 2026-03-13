-- Создаем схему, если её нет
CREATE SCHEMA IF NOT EXISTS visa_center;

-- Таблица пользователей
CREATE TABLE IF NOT EXISTS visa_center.users (
                                                 id SERIAL PRIMARY KEY,
                                                 username VARCHAR(50) NOT NULL UNIQUE,
                                                 password VARCHAR(100) NOT NULL,
                                                 email VARCHAR(100) NOT NULL UNIQUE,
                                                 is_superuser BOOLEAN DEFAULT FALSE,
                                                 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                                 updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Таблица для связи пользователей с ролями
CREATE TABLE IF NOT EXISTS visa_center.user_roles (
                                                      user_id INTEGER NOT NULL REFERENCES visa_center.users(id) ON DELETE CASCADE,
                                                      role VARCHAR(50) NOT NULL,  -- Будет хранить 'ROLE_USER', 'ROLE_SUPERUSER'
                                                      PRIMARY KEY (user_id, role)
);

-- Индекс для быстрого поиска по ролям
CREATE INDEX IF NOT EXISTS idx_user_roles_role ON visa_center.user_roles(role);

-- Таблица для хранения информации о миграциях
CREATE TABLE IF NOT EXISTS visa_center.schema_version (
                                                          version INTEGER PRIMARY KEY,
                                                          applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);