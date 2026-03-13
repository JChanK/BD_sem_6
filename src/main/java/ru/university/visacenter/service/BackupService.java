package ru.university.visacenter.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.university.visacenter.config.BackupProperties;
import ru.university.visacenter.dto.BackupInfoDto;
import ru.university.visacenter.exception.BackupException;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BackupService {

    private final BackupProperties backupProperties;

    @Value("${spring.datasource.username}")
    private String dbUser;

    @Value("${spring.datasource.password}")
    private String dbPassword;

    /**
     * Создание нового бэкапа
     */
    public BackupInfoDto createBackup() {
        log.info("Начало создания бэкапа");

        try {
            // 1. Создаем директорию для бэкапов если её нет
            Path backupDir = Paths.get(backupProperties.getDir());
            Files.createDirectories(backupDir);

            // 2. Генерируем имя файла
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String filename = String.format("backup_%s.sql", timestamp);
            Path backupPath = backupDir.resolve(filename);

            // 3. Строим команду для pg_dump
            ProcessBuilder processBuilder = buildPgDumpCommand(backupPath);

            // 4. Запускаем процесс
            Process process = processBuilder.start();

            // 5. Логируем вывод процесса (для отладки)
            logProcessOutput(process);

            // 6. Ждем завершения
            int exitCode = process.waitFor();

            if (exitCode != 0) {
                String error = readErrorStream(process);
                throw new BackupException("Ошибка создания бэкапа (код: " + exitCode + "): " + error);
            }

            // 7. Проверяем, что файл создался
            if (!Files.exists(backupPath) || Files.size(backupPath) == 0) {
                throw new BackupException("Файл бэкапа не создан или пуст");
            }

            // 8. Удаляем старые бэкапы (оставляем только maxBackups штук)
            cleanupOldBackups();

            // 9. Создаем DTO с информацией о бэкапе
            BackupInfoDto backupInfo = BackupInfoDto.builder()
                    .filename(filename)
                    .size(formatSize(Files.size(backupPath)))
                    .createdAt(LocalDateTime.now())
                    .isDownloadable(true)
                    .build();

            log.info("Бэкап успешно создан: {}", filename);
            return backupInfo;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new BackupException("Процесс создания бэкапа был прерван", e);
        } catch (Exception e) {
            log.error("Ошибка при создании бэкапа", e);
            throw new BackupException("Не удалось создать бэкап: " + e.getMessage(), e);
        }
    }

    /**
     * Получение списка всех бэкапов
     */
    public List<BackupInfoDto> listBackups() {
        try {
            Path backupDir = Paths.get(backupProperties.getDir());

            if (!Files.exists(backupDir)) {
                return Collections.emptyList();
            }

            return Files.list(backupDir)
                    .filter(path -> path.toString().endsWith(".sql"))
                    .map(this::createBackupInfoFromPath)
                    .sorted((b1, b2) -> b2.getCreatedAt().compareTo(b1.getCreatedAt())) // Сортировка по убыванию даты
                    .collect(Collectors.toList());

        } catch (IOException e) {
            log.error("Ошибка при получении списка бэкапов", e);
            throw new BackupException("Не удалось получить список бэкапов", e);
        }
    }

    /**
     * Скачивание бэкапа по имени файла
     */
    public byte[] downloadBackup(String filename) {
        try {
            // Проверяем имя файла на безопасность (защита от path traversal)
            if (filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
                throw new BackupException("Некорректное имя файла");
            }

            Path backupDir = Paths.get(backupProperties.getDir());
            Path filePath = backupDir.resolve(filename);

            // Проверяем, что файл существует и находится в директории бэкапов
            if (!Files.exists(filePath) || !filePath.normalize().startsWith(backupDir.normalize())) {
                throw new BackupException("Файл не найден");
            }

            return Files.readAllBytes(filePath);

        } catch (IOException e) {
            log.error("Ошибка при чтении файла бэкапа", e);
            throw new BackupException("Не удалось прочитать файл бэкапа", e);
        }
    }

    /**
     * Удаление бэкапа по имени файла
     */
    public void deleteBackup(String filename) {
        try {
            // Проверяем имя файла на безопасность
            if (filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
                throw new BackupException("Некорректное имя файла");
            }

            Path backupDir = Paths.get(backupProperties.getDir());
            Path filePath = backupDir.resolve(filename);

            // Проверяем, что файл существует и находится в директории бэкапов
            if (!Files.exists(filePath) || !filePath.normalize().startsWith(backupDir.normalize())) {
                throw new BackupException("Файл не найден");
            }

            Files.delete(filePath);
            log.info("Бэкап удален: {}", filename);

        } catch (IOException e) {
            log.error("Ошибка при удалении бэкапа", e);
            throw new BackupException("Не удалось удалить бэкап", e);
        }
    }

    /**
     * Построение команды для pg_dump
     */
    private ProcessBuilder buildPgDumpCommand(Path backupPath) {
        List<String> command = new ArrayList<>();

        // Путь к pg_dump
        command.add(backupProperties.getPgDumpPath());

        // Параметры подключения
        command.add("-h");
        command.add(backupProperties.getDbHost());
        command.add("-p");
        command.add(backupProperties.getDbPort());
        command.add("-U");
        command.add(dbUser);
        command.add("-d");
        command.add(backupProperties.getDbName());

        // Параметры вывода
        command.add("-f");
        command.add(backupPath.toString());

        // Дамп только указанной схемы
        command.add("-n");
        command.add(backupProperties.getDbSchema());

        // Дополнительные параметры для чистого дампа
        command.add("--clean");          // Добавить DROP перед CREATE
        command.add("--if-exists");       // Только для существующих объектов
        command.add("--create");          // Включить CREATE DATABASE

        log.debug("Команда для создания бэкапа: {}", String.join(" ", command));

        ProcessBuilder processBuilder = new ProcessBuilder(command);

        // Передаем пароль через переменную окружения (безопаснее чем в аргументах)
        processBuilder.environment().put("PGPASSWORD", dbPassword);

        return processBuilder;
    }

    /**
     * Очистка старых бэкапов (оставляем только maxBackups)
     */
    private void cleanupOldBackups() {
        try {
            Path backupDir = Paths.get(backupProperties.getDir());

            if (!Files.exists(backupDir)) {
                return;
            }

            List<Path> backups = Files.list(backupDir)
                    .filter(path -> path.toString().endsWith(".sql"))
                    .sorted((p1, p2) -> {
                        try {
                            return Files.getLastModifiedTime(p2)
                                    .compareTo(Files.getLastModifiedTime(p1));
                        } catch (IOException e) {
                            return 0;
                        }
                    })
                    .collect(Collectors.toList());

            // Удаляем лишние бэкапы
            while (backups.size() > backupProperties.getMaxBackups()) {
                Path oldestBackup = backups.remove(backups.size() - 1);
                Files.delete(oldestBackup);
                log.info("Удален старый бэкап: {}", oldestBackup.getFileName());
            }

        } catch (IOException e) {
            log.warn("Ошибка при очистке старых бэкапов", e);
        }
    }

    /**
     * Логирование вывода процесса (для отладки)
     */
    private void logProcessOutput(Process process) {
        // Логируем стандартный вывод
        new Thread(() -> {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    log.debug("pg_dump output: {}", line);
                }
            } catch (IOException e) {
                log.warn("Ошибка при чтении вывода pg_dump", e);
            }
        }).start();

        // Логируем поток ошибок
        new Thread(() -> {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getErrorStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    log.debug("pg_dump error: {}", line);
                }
            } catch (IOException e) {
                log.warn("Ошибка при чтении ошибок pg_dump", e);
            }
        }).start();
    }

    /**
     * Чтение потока ошибок процесса
     */
    private String readErrorStream(Process process) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getErrorStream()))) {
            return reader.lines().collect(Collectors.joining("\n"));
        }
    }

    /**
     * Создание BackupInfoDto из Path
     */
    private BackupInfoDto createBackupInfoFromPath(Path path) {
        try {
            return BackupInfoDto.builder()
                    .filename(path.getFileName().toString())
                    .size(formatSize(Files.size(path)))
                    .createdAt(LocalDateTime.parse(
                            extractTimestampFromFilename(path.getFileName().toString()),
                            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")))
                    .isDownloadable(true)
                    .build();
        } catch (Exception e) {
            log.warn("Не удалось создать информацию для файла: {}", path, e);
            return BackupInfoDto.builder()
                    .filename(path.getFileName().toString())
                    .size("Неизвестно")
                    .createdAt(LocalDateTime.now())
                    .isDownloadable(true)
                    .build();
        }
    }

    /**
     * Извлечение даты из имени файла
     */
    private String extractTimestampFromFilename(String filename) {
        // backup_20250218_143022.sql -> 20250218_143022
        return filename.replace("backup_", "").replace(".sql", "");
    }

    /**
     * Форматирование размера файла в человеко-читаемый вид
     */
    private String formatSize(long size) {
        String[] units = {"B", "KB", "MB", "GB", "TB"};
        int unitIndex = 0;
        double fileSize = size;

        while (fileSize > 1024 && unitIndex < units.length - 1) {
            fileSize /= 1024;
            unitIndex++;
        }

        return String.format("%.2f %s", fileSize, units[unitIndex]);
    }

}