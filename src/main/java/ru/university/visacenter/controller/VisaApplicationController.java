package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.university.visacenter.dto.VisaApplicationDto;
import ru.university.visacenter.filter.VisaApplicationFilter;
import ru.university.visacenter.mapper.VisaApplicationMapper;
import ru.university.visacenter.model.VisaApplication;
import ru.university.visacenter.service.VisaApplicationService;

import java.util.List;

@RestController
@RequestMapping("/api/visa-applications")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Визовые заявки", description = "Управление визовыми заявками в визовом центре")
public class VisaApplicationController extends BaseController<VisaApplication, VisaApplicationDto, VisaApplicationFilter> {

    private final VisaApplicationService visaApplicationService;
    private final VisaApplicationMapper visaApplicationMapper;

    @Override
    protected VisaApplicationService getService() {
        return visaApplicationService;
    }

    @Override
    protected VisaApplicationMapper getMapper() {
        return visaApplicationMapper;
    }

    // ==================== СПЕЦИАЛЬНЫЕ ЗАПРОСЫ 5.3 ====================

    @GetMapping("/special/5.3.1/visa-apps-basic")
    @Operation(summary = "5.3.1 Вывести все заявки с номером, типом визы и статусом")
    public ResponseEntity<List<Object[]>> getQuery5_3_1() {
        log.info("Выполнение запроса 5.3.1: основные данные заявок");
        List<VisaApplication> apps = visaApplicationService.getAll();
        List<Object[]> result = apps.stream()
                .map(v -> new Object[]{
                        v.getApplicationNumber(),
                        v.getApplicationStatus(),
                        v.getVisaType()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.3.2/visa-apps-payment")
    @Operation(summary = "5.3.2 Вывести основные реквизиты визовых заявок")
    public ResponseEntity<List<Object[]>> getQuery5_3_2() {
        log.info("Выполнение запроса 5.3.2: реквизиты заявок");
        List<VisaApplication> apps = visaApplicationService.getAll();
        List<Object[]> result = apps.stream()
                .map(v -> new Object[]{
                        v.getApplicationNumber(),
                        v.getConsularFee(),
                        v.getPaymentStatus()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.3.3/visa-apps-approved")
    @Operation(summary = "5.3.3 Вывести все заявки со статусом approved")
    public ResponseEntity<List<Object[]>> getQuery5_3_3() {
        log.info("Выполнение запроса 5.3.3: одобренные заявки");
        List<VisaApplication> apps = visaApplicationService.findByStatusApproved();
        List<Object[]> result = apps.stream()
                .map(v -> new Object[]{
                        v.getApplicationNumber(),
                        v.getVisaType(),
                        v.getApplicationStatus(),
                        v.getConsularFee()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.3.4/visa-apps-sorted-by-date")
    @Operation(summary = "5.3.4 Вывести заявки, отсортированные по дате подачи (сначала новые)")
    public ResponseEntity<List<Object[]>> getQuery5_3_4() {
        log.info("Выполнение запроса 5.3.4: заявки по дате");
        List<VisaApplication> apps = visaApplicationService.findAllSortedByDateDesc();
        List<Object[]> result = apps.stream()
                .map(v -> new Object[]{
                        v.getApplicationNumber(),
                        v.getApplicationDate(),
                        v.getVisaType()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.3.5/visa-apps-by-number")
    @Operation(summary = "5.3.5 Вывести все заявки, номер которых содержит 2024-01")
    public ResponseEntity<List<Object[]>> getQuery5_3_5() {
        log.info("Выполнение запроса 5.3.5: заявки за январь 2024");
        List<VisaApplication> apps = visaApplicationService.findByApplicationNumberContaining202401();
        List<Object[]> result = apps.stream()
                .map(v -> new Object[]{
                        v.getApplicationNumber(),
                        v.getApplicationDate(),
                        v.getVisaType()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.3.6/visa-apps-with-docs-inner")
    @Operation(summary = "5.3.6 Вывести заявки и приложенные документы (INNER JOIN)")
    public ResponseEntity<List<Object[]>> getQuery5_3_6() {
        log.info("Выполнение запроса 5.3.6: заявки с документами");
        return ResponseEntity.ok(visaApplicationService.findVisaAppsWithDocsInner());
    }

    @GetMapping("/special/5.3.7/visa-apps-with-docs-left")
    @Operation(summary = "5.3.7 Вывести заявки и связанные документы (LEFT JOIN)")
    public ResponseEntity<List<Object[]>> getQuery5_3_7() {
        log.info("Выполнение запроса 5.3.7: все заявки с документами");
        return ResponseEntity.ok(visaApplicationService.findVisaAppsWithDocsLeft());
    }

    @GetMapping("/special/5.3.8/docs-with-visa-apps-right")
    @Operation(summary = "5.3.8 Вывести все документы и соответствующие заявки (RIGHT JOIN)")
    public ResponseEntity<List<Object[]>> getQuery5_3_8() {
        log.info("Выполнение запроса 5.3.8: все документы с заявками");
        return ResponseEntity.ok(visaApplicationService.findDocsWithVisaAppsRight());
    }

    @GetMapping("/special/5.3.9/visa-apps-docs-full")
    @Operation(summary = "5.3.9 Вывести все заявки и все документы (FULL JOIN)")
    public ResponseEntity<List<Object[]>> getQuery5_3_9() {
        log.info("Выполнение запроса 5.3.9: все заявки и все документы");
        return ResponseEntity.ok(visaApplicationService.findAllVisaAppsAndDocs());
    }

    @GetMapping("/special/5.3.10/visa-apps-docs-cross")
    @Operation(summary = "5.3.10 Вывести все комбинации заявок и организаций (CROSS JOIN, LIMIT 15)")
    public ResponseEntity<List<Object[]>> getQuery5_3_10() {
        log.info("Выполнение запроса 5.3.10: комбинации заявок и организаций");
        return ResponseEntity.ok(visaApplicationService.findVisaAppsDocsCross());
    }
}
