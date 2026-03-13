package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.university.visacenter.dto.VisaDto;
import ru.university.visacenter.filter.VisaFilter;
import ru.university.visacenter.mapper.VisaMapper;
import ru.university.visacenter.model.Visa;
import ru.university.visacenter.service.VisaService;

import java.util.List;

@RestController
@RequestMapping("/api/visas")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Визы", description = "Управление визами в визовом центре")
public class VisaController extends BaseController<Visa, VisaDto, VisaFilter>{

    private final VisaService visaService;
    private final VisaMapper visaMapper;

    @Override
    protected VisaService getService() {
        return visaService;
    }

    @Override
    protected VisaMapper getMapper() {
        return visaMapper;
    }

    // ==================== СПЕЦИАЛЬНЫЕ ЗАПРОСЫ 5.6 ====================

    @GetMapping("/special/5.6.1/visas-basic")
    @Operation(summary = "5.6.1 Вывести все выданные визы (номер, тип, даты выдачи и окончания)")
    public ResponseEntity<List<Object[]>> getQuery5_6_1() {
        log.info("Выполнение запроса 5.6.1: основные данные виз");
        List<Visa> visas = visaService.getAll();
        List<Object[]> result = visas.stream()
                .map(v -> new Object[]{
                        v.getNumber(),
                        v.getType(),
                        v.getIssueDate(),
                        v.getExpiryDate()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.6.2/visas-details")
    @Operation(summary = "5.6.2 Вывести реквизиты выданных виз")
    public ResponseEntity<List<Object[]>> getQuery5_6_2() {
        log.info("Выполнение запроса 5.6.2: реквизиты виз");
        List<Visa> visas = visaService.getAll();
        List<Object[]> result = visas.stream()
                .map(v -> new Object[]{
                        v.getNumber(),
                        v.getType(),
                        v.getIssueDate(),
                        v.getExpiryDate(),
                        v.getNumberOfEntries()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.6.3/visas-multiple-entry")
    @Operation(summary = "5.6.3 Вывести все визы с количеством въездов больше 1")
    public ResponseEntity<List<Object[]>> getQuery5_6_3() {
        log.info("Выполнение запроса 5.6.3: мультивизы");
        List<Visa> visas = visaService.findByNumberOfEntriesGreaterThanOne();
        List<Object[]> result = visas.stream()
                .map(v -> new Object[]{
                        v.getNumber(),
                        v.getType(),
                        v.getNumberOfEntries(),
                        v.getExpiryDate()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.6.4/visas-sorted-by-expiry")
    @Operation(summary = "5.6.4 Вывести визы, отсортированные по сроку действия (по убыванию)")
    public ResponseEntity<List<Object[]>> getQuery5_6_4() {
        log.info("Выполнение запроса 5.6.4: визы по сроку действия");
        List<Visa> visas = visaService.findAllSortedByExpiryDateDesc();
        List<Object[]> result = visas.stream()
                .map(v -> new Object[]{
                        v.getNumber(),
                        v.getType(),
                        v.getIssueDate(),
                        v.getExpiryDate()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.6.5/visas-by-number")
    @Operation(summary = "5.6.5 Вывести визы, номер которых начинается на 90909")
    public ResponseEntity<List<Object[]>> getQuery5_6_5() {
        log.info("Выполнение запроса 5.6.5: визы с номером 90909");
        List<Visa> visas = visaService.findByNumberStartingWith90909();
        List<Object[]> result = visas.stream()
                .map(v -> new Object[]{
                        v.getNumber(),
                        v.getType(),
                        v.getIssueDate()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

}
