package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.university.visacenter.dto.BackupInfoDto;
import ru.university.visacenter.exception.BackupException;
import ru.university.visacenter.service.BackupService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/backup")
@RequiredArgsConstructor
@Tag(name = "Бэкапы", description = "Управление бэкапами базы данных")
public class BackupController {

    private final BackupService backupService;

    @PostMapping("/create")
    @Operation(summary = "Создать новый бэкап",
            description = "Создает бэкап базы данных, автоматически удаляя старые (хранится максимум 3)")
    public ResponseEntity<BackupInfoDto> createBackup() {
        log.info("Запрос на создание бэкапа от суперпользователя");

        try {
            BackupInfoDto backup = backupService.createBackup();
            return ResponseEntity.ok(backup);
        } catch (BackupException e) {
            log.error("Ошибка создания бэкапа: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/list")
    @Operation(summary = "Получить список всех бэкапов",
            description = "Возвращает список доступных бэкапов с информацией о каждом")
    public ResponseEntity<List<BackupInfoDto>> listBackups() {
        log.info("Запрос списка бэкапов");

        try {
            List<BackupInfoDto> backups = backupService.listBackups();
            return ResponseEntity.ok(backups);
        } catch (BackupException e) {
            log.error("Ошибка получения списка бэкапов: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/download/{filename}")
    @Operation(summary = "Скачать файл бэкапа",
            description = "Скачивает файл бэкапа по имени")
    public ResponseEntity<byte[]> downloadBackup(@PathVariable String filename) {
        log.info("Запрос на скачивание бэкапа: {}", filename);

        try {
            byte[] content = backupService.downloadBackup(filename);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .contentLength(content.length)
                    .body(content);

        } catch (BackupException e) {
            log.error("Ошибка скачивания бэкапа {}: {}", filename, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{filename}")
    @Operation(summary = "Удалить бэкап",
            description = "Удаляет файл бэкапа по имени")
    public ResponseEntity<Void> deleteBackup(@PathVariable String filename) {
        log.info("Запрос на удаление бэкапа: {}", filename);

        try {
            backupService.deleteBackup(filename);
            return ResponseEntity.noContent().build();
        } catch (BackupException e) {
            log.error("Ошибка удаления бэкапа {}: {}", filename, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}