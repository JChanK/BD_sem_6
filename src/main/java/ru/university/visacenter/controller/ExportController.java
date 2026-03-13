package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.university.visacenter.dto.SpecialQueryEnum;
import ru.university.visacenter.service.ExportDataService;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/export")
@RequiredArgsConstructor
@Tag(name = "Экспорт", description = "Экспорт данных в Excel")
public class ExportController {

    private final ExportDataService exportDataService;

    @GetMapping("/{entity}/{queryName}")
    @Operation(summary = "Экспорт специального запроса")
    public ResponseEntity<byte[]> exportSpecialQuery(
            @PathVariable String entity,
            @PathVariable String queryName) {

        log.info("Специальный запрос: {}/{}", entity, queryName);

        try {
            if (!exportDataService.isValidSpecialQuery(entity, queryName)) {
                log.warn("Специальный запрос не найден: {}/{}", entity, queryName);
                return ResponseEntity.notFound().build();
            }

            byte[] excelData = exportDataService.exportSpecialQuery(entity, queryName);
            String filename = exportDataService.generateFileName(entity + "_" + queryName);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + ".xlsx\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .contentLength(excelData.length)
                    .body(excelData);

        } catch (Exception e) {
            log.error("Ошибка при экспорте специального запроса {}/{}", entity, queryName, e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{entity}/id/{id}")
    @Operation(summary = "Экспорт записи по ID")
    public ResponseEntity<byte[]> exportById(
            @PathVariable String entity,
            @PathVariable String id) {

        log.info("Экспорт {} с ID: {}", entity, id);

        try {
            if (!id.matches("\\d+")) {
                log.warn("ID должен быть числом: {}", id);
                return ResponseEntity.badRequest().build();
            }

            Integer numericId = Integer.parseInt(id);

            if (!exportDataService.isValidEntity(entity)) {
                log.warn("Неизвестная сущность: {}", entity);
                return ResponseEntity.notFound().build();
            }

            byte[] excelData = exportDataService.exportById(entity, numericId);
            String filename = exportDataService.generateFileName(entity + "_" + numericId);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .contentLength(excelData.length)
                    .body(excelData);

        } catch (NumberFormatException e) {
            log.error("Некорректный формат ID: {}", id);
            return ResponseEntity.badRequest().build();
        } catch (IllegalArgumentException e) {
            log.error("Ошибка: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            log.error("Ошибка при экспорте {} с ID {}", entity, id, e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{entity}")
    @Operation(summary = "Экспорт всех записей")
    public ResponseEntity<byte[]> exportAll(@PathVariable String entity) {
        log.info("Экспорт всех записей: {}", entity);

        try {
            if (!exportDataService.isValidEntity(entity)) {
                log.warn("Неизвестная сущность: {}", entity);
                return ResponseEntity.notFound().build();
            }

            byte[] excelData = exportDataService.exportAll(entity);
            String filename = exportDataService.generateFileName("all_" + entity);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .contentLength(excelData.length)
                    .body(excelData);

        } catch (IllegalArgumentException e) {
            log.error("Ошибка: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            log.error("Ошибка при экспорте всех записей {}", entity, e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/list")
    @Operation(summary = "Список всех доступных специальных запросов")
    public ResponseEntity<Map<String, Object>> getAvailableQueries() {
        log.info("Запрос списка всех доступных специальных запросов");

        Map<String, Object> response = new HashMap<>();

        Map<String, List<Map<String, String>>> groupedQueries = Arrays.stream(SpecialQueryEnum.values())
                .collect(Collectors.groupingBy(
                        SpecialQueryEnum::getEntity,
                        Collectors.mapping(query -> {
                            Map<String, String> queryInfo = new HashMap<>();
                            queryInfo.put("queryName", query.getQueryName());
                            queryInfo.put("displayName", query.getDisplayName());
                            queryInfo.put("fullPath", query.getFullPath());
                            return queryInfo;
                        }, Collectors.toList())
                ));

        response.put("totalQueries", SpecialQueryEnum.values().length);
        response.put("queries", groupedQueries);

        response.put("availableEntities", Arrays.asList(
                "applicants", "employees", "visa-applications",
                "appointments", "applicant-documents", "visas", "complex"
        ));

        return ResponseEntity.ok(response);
    }
}