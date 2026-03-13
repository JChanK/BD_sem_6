package ru.university.visacenter.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.university.visacenter.dto.*;
import ru.university.visacenter.mapper.*;
import ru.university.visacenter.repository.*;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExportDataService {

    private final ExcelExportService excelExportService;

    private final ApplicantService applicantService;
    private final AppointmentService appointmentService;
    private final EmployeeService employeeService;
    private final VisaApplicationService visaApplicationService;
    private final VisaService visaService;
    private final ApplicantDocumentService applicantDocumentService;
    private final ApplicationDocumentService applicationDocumentService;

    private final ApplicantMapper applicantMapper;
    private final AppointmentMapper appointmentMapper;
    private final EmployeeMapper employeeMapper;
    private final VisaApplicationMapper visaApplicationMapper;
    private final VisaMapper visaMapper;
    private final ApplicantDocumentMapper applicantDocumentMapper;
    private final ApplicationDocumentMapper applicationDocumentMapper;

    private final ApplicantRepository applicantRepository;
    private final EmployeeRepository employeeRepository;
    private final VisaApplicationRepository visaApplicationRepository;
    private final AppointmentRepository appointmentRepository;
    private final ApplicantDocumentRepository applicantDocumentRepository;
    private final VisaRepository visaRepository;

    // ==================== ЗАЯВИТЕЛИ (applicants) ====================

    public byte[] exportApplicantById(Integer id) {
        ApplicantDto applicant = applicantMapper.toDto(applicantService.getById(id));
        return excelExportService.exportToExcel(
                List.of(applicant),
                Arrays.asList("ID", "Фамилия", "Имя", "Отчество", "Дата рождения", "Гражданство",
                        "Номер документа", "Email", "Телефон"),
                (ApplicantDto dto) -> Arrays.asList(
                        dto.getId(), dto.getLastName(), dto.getFirstName(), dto.getMiddleName(),
                        dto.getDateOfBirth(), dto.getCitizenship(), dto.getDocumentNumber(),
                        dto.getEmail(), dto.getTelephone()
                ),
                "Заявитель"
        );
    }

    public byte[] exportAllApplicants() {
        List<ApplicantDto> applicants = applicantMapper.toDtoList(applicantService.getAll());
        return excelExportService.exportToExcel(
                applicants,
                Arrays.asList("ID", "Фамилия", "Имя", "Отчество", "Дата рождения", "Гражданство",
                        "Номер документа", "Email", "Телефон"),
                (ApplicantDto dto) -> Arrays.asList(
                        dto.getId(), dto.getLastName(), dto.getFirstName(), dto.getMiddleName(),
                        dto.getDateOfBirth(), dto.getCitizenship(), dto.getDocumentNumber(),
                        dto.getEmail(), dto.getTelephone()
                ),
                "Все заявители"
        );
    }

    // ==================== ЗАПИСИ НА ПРИЁМ (appointments) ====================

    public byte[] exportAppointmentById(Integer id) {
        AppointmentDto appointment = appointmentMapper.toDto(appointmentService.getById(id));
        return excelExportService.exportToExcel(
                List.of(appointment),
                Arrays.asList("ID", "Окно", "Статус", "Тип", "Дата", "Время", "ID сотрудника", "ID заявителя", "Заметки"),
                (AppointmentDto dto) -> Arrays.asList(
                        dto.getId(), dto.getWindowNumber(), dto.getApplicationStatus(),
                        dto.getAppointmentType(), dto.getAppointmentDate(), dto.getAppointmentTime(),
                        dto.getEmployeeId(), dto.getApplicantId(), dto.getEmployeeNotes()
                ),
                "Запись на приём"
        );
    }

    public byte[] exportAllAppointments() {
        List<AppointmentDto> appointments = appointmentMapper.toDtoList(appointmentService.getAll());
        return excelExportService.exportToExcel(
                appointments,
                Arrays.asList("ID", "Окно", "Статус", "Тип", "Дата", "Время", "ID сотрудника", "ID заявителя", "Заметки"),
                (AppointmentDto dto) -> Arrays.asList(
                        dto.getId(), dto.getWindowNumber(), dto.getApplicationStatus(),
                        dto.getAppointmentType(), dto.getAppointmentDate(), dto.getAppointmentTime(),
                        dto.getEmployeeId(), dto.getApplicantId(), dto.getEmployeeNotes()
                ),
                "Все записи"
        );
    }

    // ==================== СОТРУДНИКИ (employees) ====================

    public byte[] exportEmployeeById(Integer id) {
        EmployeeDto employee = employeeMapper.toDto(employeeService.getById(id));
        return excelExportService.exportToExcel(
                List.of(employee),
                Arrays.asList("ID", "Фамилия", "Имя", "Отчество", "Должность", "Телефон",
                        "Email", "Номер паспорта", "Отдел"),
                (EmployeeDto dto) -> Arrays.asList(
                        dto.getId(), dto.getLastName(), dto.getFirstName(), dto.getMiddleName(),
                        dto.getPosition(), dto.getTelephone(), dto.getEmail(),
                        dto.getPassportNumber(), dto.getDepartment()
                ),
                "Сотрудник"
        );
    }

    public byte[] exportAllEmployees() {
        List<EmployeeDto> employees = employeeMapper.toDtoList(employeeService.getAll());
        return excelExportService.exportToExcel(
                employees,
                Arrays.asList("ID", "Фамилия", "Имя", "Отчество", "Должность", "Телефон",
                        "Email", "Номер паспорта", "Отдел"),
                (EmployeeDto dto) -> Arrays.asList(
                        dto.getId(), dto.getLastName(), dto.getFirstName(), dto.getMiddleName(),
                        dto.getPosition(), dto.getTelephone(), dto.getEmail(),
                        dto.getPassportNumber(), dto.getDepartment()
                ),
                "Все сотрудники"
        );
    }

    // ==================== ВИЗОВЫЕ ЗАЯВКИ (visa_applications) ====================

    public byte[] exportVisaApplicationById(Integer id) {
        VisaApplicationDto visaApp = visaApplicationMapper.toDto(visaApplicationService.getById(id));
        return excelExportService.exportToExcel(
                List.of(visaApp),
                Arrays.asList("ID", "Номер заявки", "Тип визы", "Статус", "Дата подачи",
                        "Консульский сбор", "Статус оплаты", "ID сотрудника", "ID заявителя"),
                (VisaApplicationDto dto) -> Arrays.asList(
                        dto.getId(), dto.getApplicationNumber(), dto.getVisaType(),
                        dto.getApplicationStatus(), dto.getApplicationDate(),
                        dto.getConsularFee(), dto.getPaymentStatus(),
                        dto.getEmployeeId(), dto.getApplicantId()
                ),
                "Визовая заявка"
        );
    }

    public byte[] exportAllVisaApplications() {
        List<VisaApplicationDto> visaApps = visaApplicationMapper.toDtoList(visaApplicationService.getAll());
        return excelExportService.exportToExcel(
                visaApps,
                Arrays.asList("ID", "Номер заявки", "Тип визы", "Статус", "Дата подачи",
                        "Консульский сбор", "Статус оплаты", "ID сотрудника", "ID заявителя"),
                (VisaApplicationDto dto) -> Arrays.asList(
                        dto.getId(), dto.getApplicationNumber(), dto.getVisaType(),
                        dto.getApplicationStatus(), dto.getApplicationDate(),
                        dto.getConsularFee(), dto.getPaymentStatus(),
                        dto.getEmployeeId(), dto.getApplicantId()
                ),
                "Все визовые заявки"
        );
    }

    // ==================== ВИЗЫ (visas) ====================

    public byte[] exportVisaById(Integer id) {
        VisaDto visa = visaMapper.toDto(visaService.getById(id));
        return excelExportService.exportToExcel(
                List.of(visa),
                Arrays.asList("ID", "Номер визы", "Тип", "Дата выдачи", "Дата истечения",
                        "Цель выдачи", "Кол-во въездов", "ID заявки"),
                (VisaDto dto) -> Arrays.asList(
                        dto.getId(), dto.getNumber(), dto.getType(),
                        dto.getIssueDate(), dto.getExpiryDate(),
                        dto.getPurposeOfIssue(), dto.getNumberOfEntries(),
                        dto.getInputApplicationId()
                ),
                "Виза"
        );
    }

    public byte[] exportAllVisas() {
        List<VisaDto> visas = visaMapper.toDtoList(visaService.getAll());
        return excelExportService.exportToExcel(
                visas,
                Arrays.asList("ID", "Номер визы", "Тип", "Дата выдачи", "Дата истечения",
                        "Цель выдачи", "Кол-во въездов", "ID заявки"),
                (VisaDto dto) -> Arrays.asList(
                        dto.getId(), dto.getNumber(), dto.getType(),
                        dto.getIssueDate(), dto.getExpiryDate(),
                        dto.getPurposeOfIssue(), dto.getNumberOfEntries(),
                        dto.getInputApplicationId()
                ),
                "Все визы"
        );
    }

    // ==================== ДОКУМЕНТЫ ЗАЯВИТЕЛЯ (applicant_documents) ====================

    public byte[] exportApplicantDocumentById(Integer id) {
        ApplicantDocumentDto doc = applicantDocumentMapper.toDto(applicantDocumentService.getById(id));
        return excelExportService.exportToExcel(
                List.of(doc),
                Arrays.asList("ID", "Наличие приглашения", "Дата выдачи", "Срок действия",
                        "Обязательный", "Организация", "Предыдущий въезд"),
                (ApplicantDocumentDto dto) -> Arrays.asList(
                        dto.getId(), dto.getInvitationAvailable(), dto.getIssueDate(),
                        dto.getValidityPeriod(), dto.getMandatory(),
                        dto.getIssuingOrganization(), dto.getPreviousEntry()
                ),
                "Документ заявителя"
        );
    }

    public byte[] exportAllApplicantDocuments() {
        List<ApplicantDocumentDto> docs = applicantDocumentMapper.toDtoList(applicantDocumentService.getAll());
        return excelExportService.exportToExcel(
                docs,
                Arrays.asList("ID", "Наличие приглашения", "Дата выдачи", "Срок действия",
                        "Обязательный", "Организация", "Предыдущий въезд"),
                (ApplicantDocumentDto dto) -> Arrays.asList(
                        dto.getId(), dto.getInvitationAvailable(), dto.getIssueDate(),
                        dto.getValidityPeriod(), dto.getMandatory(),
                        dto.getIssuingOrganization(), dto.getPreviousEntry()
                ),
                "Все документы"
        );
    }

    // ==================== СВЯЗЬ ЗАЯВОК С ДОКУМЕНТАМИ (application_documents) ====================

    public byte[] exportApplicationDocumentById(Integer id) {
        ApplicationDocumentDto appDoc = applicationDocumentMapper.toDto(applicationDocumentService.getById(id));
        return excelExportService.exportToExcel(
                List.of(appDoc),
                Arrays.asList("ID", "ID заявки", "ID документа"),
                (ApplicationDocumentDto dto) -> Arrays.asList(
                        dto.getId(), dto.getK1(), dto.getK2()
                ),
                "Связь заявка-документ"
        );
    }

    public byte[] exportAllApplicationDocuments() {
        List<ApplicationDocumentDto> appDocs = applicationDocumentMapper.toDtoList(applicationDocumentService.getAll());
        return excelExportService.exportToExcel(
                appDocs,
                Arrays.asList("ID", "ID заявки", "ID документа"),
                (ApplicationDocumentDto dto) -> Arrays.asList(
                        dto.getId(), dto.getK1(), dto.getK2()
                ),
                "Все связи заявка-документ"
        );
    }

    // ==================== УНИВЕРСАЛЬНЫЕ МЕТОДЫ ====================

    public byte[] exportById(String entity, Integer id) {
        switch (entity) {
            case "applicants":
                return exportApplicantById(id);
            case "appointments":
                return exportAppointmentById(id);
            case "employees":
                return exportEmployeeById(id);
            case "visa-applications":
            case "visa_applications":
                return exportVisaApplicationById(id);
            case "visas":
                return exportVisaById(id);
            case "applicant-documents":
            case "applicant_documents":
                return exportApplicantDocumentById(id);
            case "application-documents":
            case "application_documents":
                return exportApplicationDocumentById(id);
            default:
                throw new IllegalArgumentException("Неизвестная сущность: " + entity);
        }
    }

    public byte[] exportAll(String entity) {
        switch (entity) {
            case "applicants":
                return exportAllApplicants();
            case "appointments":
                return exportAllAppointments();
            case "employees":
                return exportAllEmployees();
            case "visa-applications":
            case "visa_applications":
                return exportAllVisaApplications();
            case "visas":
                return exportAllVisas();
            case "applicant-documents":
            case "applicant_documents":
                return exportAllApplicantDocuments();
            case "application-documents":
            case "application_documents":
                return exportAllApplicationDocuments();
            default:
                throw new IllegalArgumentException("Неизвестная сущность: " + entity);
        }
    }

    public boolean isValidEntity(String entity) {
        return switch (entity) {
            case "applicants", "appointments", "employees",
                 "visa-applications", "visa_applications",
                 "visas", "applicant-documents", "applicant_documents",
                 "application-documents", "application_documents" -> true;
            default -> false;
        };
    }

    public String generateFileName(String prefix) {
        return excelExportService.generateFileName(prefix);
    }

    public boolean isValidSpecialQuery(String entity, String queryName) {
        return SpecialQueryEnum.findByPath(entity, queryName) != null;
    }

    // ==================== ЭКСПОРТ СПЕЦИАЛЬНЫХ ЗАПРОСОВ ====================

    /**
     * Экспорт специального запроса
     * @param entity сущность (applicants, appointments, etc.)
     * @param queryName название запроса (today, by-status, etc.)
     */
    public byte[] exportSpecialQuery(String entity, String queryName) {
        log.info("Выполнение специального запроса: {}/{}", entity, queryName);

        // Находим запрос в enum
        SpecialQueryEnum query = SpecialQueryEnum.findByPath(entity, queryName);
        if (query == null) {
            throw new IllegalArgumentException("Специальный запрос не найден: " + entity + "/" + queryName);
        }

        // Получаем данные в зависимости от запроса
        List<?> data = executeSpecialQuery(query);

        // Экспортируем в Excel
        return excelExportService.exportToExcel(
                data,
                query.getHeaders(),
                query.getTypedRowMapper(),
                query.getDisplayName()
        );
    }

    /**
     * Выполнение специального запроса
     */
    private List<?> executeSpecialQuery(SpecialQueryEnum query) {
        switch (query) {
            // ==================== ЗАПРОСЫ 5.1 ДЛЯ ЗАЯВИТЕЛЕЙ ====================
            case QUERY_5_1_1_APPLICANTS_ALL:
                return applicantMapper.toDtoList(applicantService.getAll());

            case QUERY_5_1_2_APPLICANTS_CONTACTS:
                return applicantMapper.toDtoList(applicantService.getAll());

            case QUERY_5_1_3_APPLICANTS_BY_COUNTRY:
                return applicantMapper.toDtoList(applicantService.findByCitizenshipBelarus());

            case QUERY_5_1_4_APPLICANTS_SORTED_BY_LASTNAME:
                return applicantMapper.toDtoList(applicantService.findAllSortedByLastName());

            case QUERY_5_1_5_APPLICANTS_GMAIL:
                return applicantMapper.toDtoList(applicantService.findByGmail());

            case QUERY_5_1_6_APPLICANTS_WITH_APPOINTMENTS_INNER:
                return applicantService.findApplicantsWithAppointmentsInner();

            case QUERY_5_1_7_APPLICANTS_WITH_APPOINTMENTS_LEFT:
                return applicantService.findApplicantsWithAppointmentsLeft();

            case QUERY_5_1_8_APPOINTMENTS_WITH_APPLICANTS_RIGHT:
                return applicantService.findAppointmentsWithApplicantsRight();

            case QUERY_5_1_9_APPLICANTS_APPOINTMENTS_FULL:
                return applicantService.findApplicantsAppointmentsFull();

            case QUERY_5_1_10_APPLICANTS_APPOINTMENTS_CROSS:
                return applicantService.findApplicantsAppointmentsCross();

            // ==================== ЗАПРОСЫ 5.2 ДЛЯ СОТРУДНИКОВ ====================
            case QUERY_5_2_1_EMPLOYEES_ALL:
                return employeeMapper.toDtoList(employeeService.getAll());

            case QUERY_5_2_2_EMPLOYEES_CONSULAR:
                return employeeMapper.toDtoList(employeeService.findByConsularDepartment());

            case QUERY_5_2_3_EMPLOYEES_SORTED_BY_POSITION:
                return employeeMapper.toDtoList(employeeService.findAllSortedByPosition());

            case QUERY_5_2_4_EMPLOYEES_POSITION_SORT:
                return employeeMapper.toDtoList(employeeService.findAllSortedByPosition());

            case QUERY_5_2_5_EMPLOYEES_VELCOM:
                return employeeMapper.toDtoList(employeeService.findByTelephoneVelcom());

            case QUERY_5_2_6_EMPLOYEES_WITH_APPOINTMENTS:
                return employeeService.findEmployeesWithAppointments();

            case QUERY_5_2_7_EMPLOYEES_WITH_VISAS:
                return employeeService.findEmployeesWithVisas();

            case QUERY_5_2_8_VISAS_WITH_EMPLOYEES:
                return employeeService.findVisasWithEmployees();

            case QUERY_5_2_9_EMPLOYEES_VISAS_FULL:
                return employeeService.findAllEmployeesAndVisas();

            case QUERY_5_2_10_EMPLOYEES_VISAS_CROSS:
                return employeeService.findEmployeesVisasCross();

            // ==================== ЗАПРОСЫ 5.3 ДЛЯ ВИЗОВЫХ ЗАЯВОК ====================
            case QUERY_5_3_1_VISA_APPS_BASIC:
                return visaApplicationMapper.toDtoList(visaApplicationService.getAll());

            case QUERY_5_3_2_VISA_APPS_PAYMENT:
                return visaApplicationMapper.toDtoList(visaApplicationService.getAll());

            case QUERY_5_3_3_VISA_APPS_APPROVED:
                return visaApplicationMapper.toDtoList(visaApplicationService.findByStatusApproved());

            case QUERY_5_3_4_VISA_APPS_SORTED_BY_DATE:
                return visaApplicationMapper.toDtoList(visaApplicationService.findAllSortedByDateDesc());

            case QUERY_5_3_5_VISA_APPS_BY_NUMBER:
                return visaApplicationMapper.toDtoList(visaApplicationService.findByApplicationNumberContaining202401());

            case QUERY_5_3_6_VISA_APPS_WITH_DOCS_INNER:
                return visaApplicationService.findVisaAppsWithDocsInner();

            case QUERY_5_3_7_VISA_APPS_WITH_DOCS_LEFT:
                return visaApplicationService.findVisaAppsWithDocsLeft();

            case QUERY_5_3_8_DOCS_WITH_VISA_APPS_RIGHT:
                return visaApplicationService.findDocsWithVisaAppsRight();

            case QUERY_5_3_9_VISA_APPS_DOCS_FULL:
                return visaApplicationService.findAllVisaAppsAndDocs();

            case QUERY_5_3_10_VISA_APPS_DOCS_CROSS:
                return visaApplicationService.findVisaAppsDocsCross();

            // ==================== ЗАПРОСЫ 5.4 ДЛЯ ЗАПИСЕЙ ====================
            case QUERY_5_4_1_APPOINTMENTS_BASIC:
                return appointmentMapper.toDtoList(appointmentService.getAll());

            case QUERY_5_4_2_APPOINTMENTS_SCHEDULE:
                return appointmentMapper.toDtoList(appointmentService.getAll());

            case QUERY_5_4_3_APPOINTMENTS_PRIMARY:
                return appointmentMapper.toDtoList(appointmentService.findByPrimarySubmission());

            case QUERY_5_4_4_APPOINTMENTS_SORTED:
                return appointmentMapper.toDtoList(appointmentService.findAllSortedByDateTime());

            case QUERY_5_4_5_APPOINTMENTS_WITH_NOTES:
                return appointmentMapper.toDtoList(appointmentService.findByNotesContainingDocument());

            // ==================== ЗАПРОСЫ 5.5 ДЛЯ ДОКУМЕНТОВ ====================
            case QUERY_5_5_1_DOCUMENTS_BASIC:
                return applicantDocumentMapper.toDtoList(applicantDocumentService.getAll());

            case QUERY_5_5_2_DOCUMENTS_INFO:
                return applicantDocumentMapper.toDtoList(applicantDocumentService.getAll());

            case QUERY_5_5_3_DOCUMENTS_MANDATORY:
                return applicantDocumentMapper.toDtoList(applicantDocumentService.findByMandatory());

            case QUERY_5_5_4_DOCUMENTS_SORTED_BY_DATE:
                return applicantDocumentMapper.toDtoList(applicantDocumentService.findAllSortedByIssueDate());

            case QUERY_5_5_5_DOCUMENTS_OOO:
                return applicantDocumentMapper.toDtoList(applicantDocumentService.findByIssuingOrganizationContainingOOO());

            // ==================== ЗАПРОСЫ 5.6 ДЛЯ ВИЗ ====================
            case QUERY_5_6_1_VISAS_BASIC:
                return visaMapper.toDtoList(visaService.getAll());

            case QUERY_5_6_2_VISAS_DETAILS:
                return visaMapper.toDtoList(visaService.getAll());

            case QUERY_5_6_3_VISAS_MULTIPLE_ENTRY:
                return visaMapper.toDtoList(visaService.findByNumberOfEntriesGreaterThanOne());

            case QUERY_5_6_4_VISAS_SORTED_BY_EXPIRY:
                return visaMapper.toDtoList(visaService.findAllSortedByExpiryDateDesc());

            case QUERY_5_6_5_VISAS_BY_NUMBER:
                return visaMapper.toDtoList(visaService.findByNumberStartingWith90909());

            // ==================== ЗАПРОСЫ 6 (СЛОЖНЫЕ) ====================
            case QUERY_6_1_COUNTRIES_STATS:
                return applicantRepository.getCountryStatistics();

            case QUERY_6_2_EMPLOYEES_ABOVE_AVG:
                return employeeRepository.getEmployeesAboveAverage();

            case QUERY_6_3_VISA_TYPES_ABOVE_AVG:
                return visaApplicationRepository.getVisaTypesAboveAverage();

            case QUERY_6_4_APPOINTMENT_TYPES_IN_RANGE:
                return appointmentRepository.getAppointmentTypesInRange();

            case QUERY_6_5_ORGS_ABOVE_AVG:
                return applicantDocumentRepository.getOrganizationsAboveAverage();

            case QUERY_6_6_VISA_TYPES_ANALYSIS:
                return visaRepository.getVisaTypesAnalysis();

            default:
                throw new UnsupportedOperationException("Запрос не поддерживается: " + query);
        }
    }
}