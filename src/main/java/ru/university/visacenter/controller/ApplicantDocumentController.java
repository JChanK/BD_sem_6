package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.university.visacenter.dto.ApplicantDocumentDto;
import ru.university.visacenter.filter.ApplicantDocumentFilter;
import ru.university.visacenter.mapper.ApplicantDocumentMapper;
import ru.university.visacenter.model.ApplicantDocument;
import ru.university.visacenter.service.ApplicantDocumentService;

import java.util.List;

@RestController
@RequestMapping("/api/applicant-documents")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Документы заявителя", description = "Управление документами заявителя в визовом центре")
public class ApplicantDocumentController extends BaseController<ApplicantDocument, ApplicantDocumentDto, ApplicantDocumentFilter> {

    private final ApplicantDocumentService applicantDocumentService;
    private final ApplicantDocumentMapper applicantDocumentMapper;

    @Override
    protected ApplicantDocumentService getService() {
        return applicantDocumentService;
    }

    @Override
    protected ApplicantDocumentMapper getMapper() {
        return applicantDocumentMapper;
    }

// ==================== СПЕЦИАЛЬНЫЕ ЗАПРОСЫ 5.5 ====================

    @GetMapping("/special/5.5.1/documents-basic")
    @Operation(summary = "5.5.1 Вывести все документы (организация, дата выдачи, срок действия)")
    public ResponseEntity<List<Object[]>> getQuery5_5_1() {
        log.info("Выполнение запроса 5.5.1: основные данные документов");
        List<ApplicantDocument> docs = applicantDocumentService.getAll();
        List<Object[]> result = docs.stream()
                .map(d -> new Object[]{
                        d.getIssuingOrganization(),
                        d.getIssueDate(),
                        d.getValidityPeriod()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.5.2/documents-info")
    @Operation(summary = "5.5.2 Вывести информацию о документах заявителей")
    public ResponseEntity<List<Object[]>> getQuery5_5_2() {
        log.info("Выполнение запроса 5.5.2: информация о документах");
        List<ApplicantDocument> docs = applicantDocumentService.getAll();
        List<Object[]> result = docs.stream()
                .map(d -> new Object[]{
                        d.getIssuingOrganization(),
                        d.getIssueDate(),
                        d.getValidityPeriod(),
                        d.getMandatory()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.5.3/documents-mandatory")
    @Operation(summary = "5.5.3 Вывести все обязательные документы")
    public ResponseEntity<List<Object[]>> getQuery5_5_3() {
        log.info("Выполнение запроса 5.5.3: обязательные документы");
        List<ApplicantDocument> docs = applicantDocumentService.findByMandatory();
        List<Object[]> result = docs.stream()
                .map(d -> new Object[]{
                        d.getId(),
                        d.getInvitationAvailable(),
                        d.getIssueDate(),
                        d.getValidityPeriod(),
                        d.getMandatory(),
                        d.getIssuingOrganization(),
                        d.getPreviousEntry()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.5.4/documents-sorted-by-date")
    @Operation(summary = "5.5.4 Вывести документы, отсортированные по дате выдачи")
    public ResponseEntity<List<Object[]>> getQuery5_5_4() {
        log.info("Выполнение запроса 5.5.4: документы по дате");
        List<ApplicantDocument> docs = applicantDocumentService.findAllSortedByIssueDate();
        List<Object[]> result = docs.stream()
                .map(d -> new Object[]{
                        d.getIssuingOrganization(),
                        d.getIssueDate(),
                        d.getValidityPeriod()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.5.5/documents-ooo")
    @Operation(summary = "5.5.5 Вывести все документы, выданные организациями, содержащими ООО")
    public ResponseEntity<List<Object[]>> getQuery5_5_5() {
        log.info("Выполнение запроса 5.5.5: документы от ООО");
        List<ApplicantDocument> docs = applicantDocumentService.findByIssuingOrganizationContainingOOO();
        List<Object[]> result = docs.stream()
                .map(d -> new Object[]{
                        d.getIssuingOrganization(),
                        d.getIssueDate()
                })
                .toList();
        return ResponseEntity.ok(result);
    }
}
