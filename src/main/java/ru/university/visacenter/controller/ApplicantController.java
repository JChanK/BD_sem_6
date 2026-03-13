package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.university.visacenter.dto.ApplicantDto;
import ru.university.visacenter.filter.ApplicantFilter;
import ru.university.visacenter.mapper.ApplicantMapper;
import ru.university.visacenter.model.Applicant;
import ru.university.visacenter.service.ApplicantService;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Заявители", description = "Управление заявителями в визовом центре")
public class ApplicantController extends BaseController<Applicant, ApplicantDto, ApplicantFilter> {

    private final ApplicantService applicantService;
    private final ApplicantMapper applicantMapper;

    @Override
    protected ApplicantService getService() {
        return applicantService;
    }

    @Override
    protected ApplicantMapper getMapper() {
        return applicantMapper;
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<ApplicantDto> getById(@PathVariable Integer id) {
        return super.getById(id);
    }

    // ==================== СПЕЦИАЛЬНЫЕ ЗАПРОСЫ 5.1 ====================

    @GetMapping("/special/5.1.1/all-applicants")
    @Operation(summary = "5.1.1 Вывести всех заявителей с ФИО, датой рождения, гражданством")
    public ResponseEntity<List<Object[]>> getQuery5_1_1() {
        log.info("Выполнение запроса 5.1.1: все заявители с основными данными");
        List<Applicant> applicants = applicantService.getAll();
        List<Object[]> result = applicants.stream()
                .map(a -> new Object[]{
                        a.getLastName(),
                        a.getFirstName(),
                        a.getMiddleName(),
                        a.getDateOfBirth(),
                        a.getCitizenship()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.1.2/applicants-contacts")
    @Operation(summary = "5.1.2 Вывести ФИО, номер документа и почту всех заявителей")
    public ResponseEntity<List<Object[]>> getQuery5_1_2() {
        log.info("Выполнение запроса 5.1.2: контактные данные заявителей");
        List<Applicant> applicants = applicantService.getAll();
        List<Object[]> result = applicants.stream()
                .map(a -> new Object[]{
                        a.getLastName(),
                        a.getFirstName(),
                        a.getEmail(),
                        a.getTelephone()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.1.3/applicants-by-country")
    @Operation(summary = "5.1.3 Вывести всех заявителей из Республики Беларусь")
    public ResponseEntity<List<Object[]>> getQuery5_1_3() {
        log.info("Выполнение запроса 5.1.3: заявители из Беларуси");
        List<Applicant> applicants = applicantService.findByCitizenshipBelarus();
        List<Object[]> result = applicants.stream()
                .map(a -> new Object[]{
                        a.getLastName(),
                        a.getFirstName(),
                        a.getCitizenship(),
                        a.getDocumentNumber()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.1.4/applicants-sorted-by-lastname")
    @Operation(summary = "5.1.4 Вывести всех заявителей, отсортированных по фамилии в алфавитном порядке")
    public ResponseEntity<List<Object[]>> getQuery5_1_4() {
        log.info("Выполнение запроса 5.1.4: заявители по алфавиту");
        List<Applicant> applicants = applicantService.findAllSortedByLastName();
        List<Object[]> result = applicants.stream()
                .map(a -> new Object[]{
                        a.getLastName(),
                        a.getFirstName(),
                        a.getDateOfBirth()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.1.5/applicants-gmail")
    @Operation(summary = "5.1.5 Вывести всех заявителей, у которых email находится на домене gmail.com")
    public ResponseEntity<List<Object[]>> getQuery5_1_5() {
        log.info("Выполнение запроса 5.1.5: заявители с Gmail");
        List<Applicant> applicants = applicantService.findByGmail();
        List<Object[]> result = applicants.stream()
                .map(a -> new Object[]{
                        a.getLastName(),
                        a.getFirstName(),
                        a.getEmail()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.1.6/applicants-with-appointments-inner")
    @Operation(summary = "5.1.6 Вывести всех заявителей и их записи на прием (INNER JOIN)")
    public ResponseEntity<List<Object[]>> getQuery5_1_6() {
        log.info("Выполнение запроса 5.1.6: заявители с записями на прием");
        return ResponseEntity.ok(applicantService.findApplicantsWithAppointmentsInner());
    }

    @GetMapping("/special/5.1.7/applicants-with-appointments-left")
    @Operation(summary = "5.1.7 Вывести всех заявителей и их записи на прием (LEFT JOIN)")
    public ResponseEntity<List<Object[]>> getQuery5_1_7() {
        log.info("Выполнение запроса 5.1.7: все заявители с записями (включая без записей)");
        return ResponseEntity.ok(applicantService.findApplicantsWithAppointmentsLeft());
    }

    @GetMapping("/special/5.1.8/appointments-with-applicants-right")
    @Operation(summary = "5.1.8 Вывести всех заявителей соответствующие приемы (RIGHT JOIN)")
    public ResponseEntity<List<Object[]>> getQuery5_1_8() {
        log.info("Выполнение запроса 5.1.8: все записи с заявителями");
        return ResponseEntity.ok(applicantService.findAppointmentsWithApplicantsRight());
    }

    @GetMapping("/special/5.1.9/applicants-appointments-full")
    @Operation(summary = "5.1.9 Вывести всех заявителей и их приемы (FULL JOIN)")
    public ResponseEntity<List<Object[]>> getQuery5_1_9() {
        log.info("Выполнение запроса 5.1.9: все заявители и все записи");
        return ResponseEntity.ok(applicantService.findApplicantsAppointmentsFull());
    }

    @GetMapping("/special/5.1.10/applicants-appointments-cross")
    @Operation(summary = "5.1.10 Вывести комбинации заявителей и их окон приема (CROSS JOIN, LIMIT 15)")
    public ResponseEntity<List<Object[]>> getQuery5_1_10() {
        log.info("Выполнение запроса 5.1.10: комбинации заявителей и окон (первые 15)");
        return ResponseEntity.ok(applicantService.findApplicantsAppointmentsCross());
    }
}
