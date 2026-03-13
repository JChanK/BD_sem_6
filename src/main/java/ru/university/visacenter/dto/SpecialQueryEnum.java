package ru.university.visacenter.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Enum для всех специальных запросов в системе
 */
@Getter
@RequiredArgsConstructor
public enum SpecialQueryEnum {

    // ==================== ЗАПРОСЫ 5.1 ДЛЯ ЗАЯВИТЕЛЕЙ (applicants) ====================

    QUERY_5_1_1_APPLICANTS_ALL(
            "applicants",
            "5.1.1-all-applicants",
            "5.1.1 Вывести всех заявителей с ФИО, датой рождения, гражданством",
            "Все заявители с основными данными",
            Arrays.asList("Фамилия", "Имя", "Отчество", "Дата рождения", "Гражданство"),
            (ApplicantDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getMiddleName(),
                    dto.getDateOfBirth(),
                    dto.getCitizenship()
            )
    ),

    QUERY_5_1_2_APPLICANTS_CONTACTS(
            "applicants",
            "5.1.2-applicants-contacts",
            "5.1.2 Вывести ФИО, номер документа и почту всех заявителей",
            "Контактные данные заявителей",
            Arrays.asList("Фамилия", "Имя", "Email", "Телефон"),
            (ApplicantDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getEmail(),
                    dto.getTelephone()
            )
    ),

    QUERY_5_1_3_APPLICANTS_BY_COUNTRY(
            "applicants",
            "5.1.3-applicants-by-country",
            "5.1.3 Вывести всех заявителей из Республики Беларусь",
            "Заявители из Беларуси",
            Arrays.asList("Фамилия", "Имя", "Гражданство", "Номер документа"),
            (ApplicantDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getCitizenship(),
                    dto.getDocumentNumber()
            )
    ),

    QUERY_5_1_4_APPLICANTS_SORTED_BY_LASTNAME(
            "applicants",
            "5.1.4-applicants-sorted-by-lastname",
            "5.1.4 Вывести всех заявителей, отсортированных по фамилии в алфавитном порядке",
            "Заявители по алфавиту",
            Arrays.asList("Фамилия", "Имя", "Дата рождения"),
            (ApplicantDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getDateOfBirth()
            )
    ),

    QUERY_5_1_5_APPLICANTS_GMAIL(
            "applicants",
            "5.1.5-applicants-gmail",
            "5.1.5 Вывести всех заявителей, у которых email находится на домене gmail.com",
            "Заявители с Gmail",
            Arrays.asList("Фамилия", "Имя", "Email"),
            (ApplicantDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getEmail()
            )
    ),

    QUERY_5_1_6_APPLICANTS_WITH_APPOINTMENTS_INNER(
            "applicants",
            "5.1.6-applicants-with-appointments-inner",
            "5.1.6 Вывести всех заявителей и их записи на прием (INNER JOIN)",
            "Заявители с записями на прием",
            Arrays.asList("Фамилия", "Имя", "Дата приема", "Тип приема"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2], data[3]
            )
    ),

    QUERY_5_1_7_APPLICANTS_WITH_APPOINTMENTS_LEFT(
            "applicants",
            "5.1.7-applicants-with-appointments-left",
            "5.1.7 Вывести всех заявителей и их записи на прием (LEFT JOIN)",
            "Все заявители с записями (включая без записей)",
            Arrays.asList("Фамилия", "Имя", "Дата приема"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    QUERY_5_1_8_APPOINTMENTS_WITH_APPLICANTS_RIGHT(
            "applicants",
            "5.1.8-appointments-with-applicants-right",
            "5.1.8 Вывести всех заявителей соответствующие приемы (RIGHT JOIN)",
            "Все записи с заявителями",
            Arrays.asList("Фамилия", "Имя", "Дата приема"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    QUERY_5_1_9_APPLICANTS_APPOINTMENTS_FULL(
            "applicants",
            "5.1.9-applicants-appointments-full",
            "5.1.9 Вывести всех заявителей и их приемы (FULL JOIN)",
            "Все заявители и все записи",
            Arrays.asList("Фамилия", "Имя", "Дата приема"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    QUERY_5_1_10_APPLICANTS_APPOINTMENTS_CROSS(
            "applicants",
            "5.1.10-applicants-appointments-cross",
            "5.1.10 Вывести комбинации заявителей и их окон приема (CROSS JOIN, LIMIT 15)",
            "Комбинации заявителей и окон (первые 15)",
            Arrays.asList("Фамилия", "Имя", "Номер окна"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    // ==================== ЗАПРОСЫ 5.2 ДЛЯ СОТРУДНИКОВ (employees) ====================

    QUERY_5_2_1_EMPLOYEES_ALL(
            "employees",
            "5.2.1-employees-all",
            "5.2.1 Вывести список всех сотрудников с ФИО, должностью и отделом",
            "Все сотрудники",
            Arrays.asList("Фамилия", "Имя", "Отчество", "Должность", "Отдел"),
            (EmployeeDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getMiddleName(),
                    dto.getPosition(),
                    dto.getDepartment()
            )
    ),

    QUERY_5_2_2_EMPLOYEES_CONSULAR(
            "employees",
            "5.2.2-employees-consular",
            "5.2.2 Вывести всех сотрудников из консульского отдела",
            "Сотрудники консульского отдела",
            Arrays.asList("ID", "Фамилия", "Имя", "Отчество", "Должность", "Телефон", "Email", "Номер паспорта", "Отдел"),
            (EmployeeDto dto) -> Arrays.asList(
                    dto.getId(),
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getMiddleName(),
                    dto.getPosition(),
                    dto.getTelephone(),
                    dto.getEmail(),
                    dto.getPassportNumber(),
                    dto.getDepartment()
            )
    ),

    QUERY_5_2_3_EMPLOYEES_SORTED_BY_POSITION(
            "employees",
            "5.2.3-employees-sorted-by-position",
            "5.2.3 Вывести всех сотрудников, отсортированных по должности",
            "Сотрудники по должностям",
            Arrays.asList("Фамилия", "Имя", "Должность"),
            (EmployeeDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getPosition()
            )
    ),

    QUERY_5_2_4_EMPLOYEES_POSITION_SORT(
            "employees",
            "5.2.4-employees-position-sort",
            "5.2.4 Вывести всех сотрудников, отсортированных по должности",
            "Сотрудники по должностям",
            Arrays.asList("Фамилия", "Имя", "Должность"),
            (EmployeeDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getPosition()
            )
    ),

    QUERY_5_2_5_EMPLOYEES_VELCOM(
            "employees",
            "5.2.5-employees-velcom",
            "5.2.5 Вывести всех сотрудников, у которых номер телефона начинается на +37529",
            "Сотрудники с номером Velcom",
            Arrays.asList("Фамилия", "Имя", "Телефон"),
            (EmployeeDto dto) -> Arrays.asList(
                    dto.getLastName(),
                    dto.getFirstName(),
                    dto.getTelephone()
            )
    ),

    QUERY_5_2_6_EMPLOYEES_WITH_APPOINTMENTS(
            "employees",
            "5.2.6-employees-with-appointments",
            "5.2.6 Вывести всех сотрудников и выданные ими визы (через appointments)",
            "Сотрудники и их приемы",
            Arrays.asList("Фамилия", "Имя", "Дата приема", "Тип приема"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2], data[3]
            )
    ),

    QUERY_5_2_7_EMPLOYEES_WITH_VISAS(
            "employees",
            "5.2.7-employees-with-visas",
            "5.2.7 Вывести всех сотрудников и обработанные ими визы",
            "Сотрудники и выданные визы",
            Arrays.asList("Фамилия", "Имя", "Номер визы"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    QUERY_5_2_8_VISAS_WITH_EMPLOYEES(
            "employees",
            "5.2.8-visas-with-employees",
            "5.2.8 Вывести все визы и ответственных сотрудников",
            "Визы и сотрудники",
            Arrays.asList("Фамилия", "Имя", "Номер визы"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    QUERY_5_2_9_EMPLOYEES_VISAS_FULL(
            "employees",
            "5.2.9-employees-visas-full",
            "5.2.9 Вывести всех сотрудников и все визы",
            "Все сотрудники и все визы",
            Arrays.asList("Фамилия", "Имя", "Номер визы"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    QUERY_5_2_10_EMPLOYEES_VISAS_CROSS(
            "employees",
            "5.2.10-employees-visas-cross",
            "5.2.10 Вывести все комбинации сотрудников и типов виз",
            "Комбинации сотрудников и виз",
            Arrays.asList("Фамилия", "Имя", "Номер визы"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    // ==================== ЗАПРОСЫ 5.3 ДЛЯ ВИЗОВЫХ ЗАЯВОК (visa-applications) ====================

    QUERY_5_3_1_VISA_APPS_BASIC(
            "visa-applications",
            "5.3.1-visa-apps-basic",
            "5.3.1 Вывести все заявки с номером, типом визы и статусом",
            "Основные данные заявок",
            Arrays.asList("Номер заявки", "Статус", "Тип визы"),
            (VisaApplicationDto dto) -> Arrays.asList(
                    dto.getApplicationNumber(),
                    dto.getApplicationStatus(),
                    dto.getVisaType()
            )
    ),

    QUERY_5_3_2_VISA_APPS_PAYMENT(
            "visa-applications",
            "5.3.2-visa-apps-payment",
            "5.3.2 Вывести основные реквизиты визовых заявок",
            "Реквизиты заявок",
            Arrays.asList("Номер заявки", "Консульский сбор", "Статус оплаты"),
            (VisaApplicationDto dto) -> Arrays.asList(
                    dto.getApplicationNumber(),
                    dto.getConsularFee(),
                    dto.getPaymentStatus()
            )
    ),

    QUERY_5_3_3_VISA_APPS_APPROVED(
            "visa-applications",
            "5.3.3-visa-apps-approved",
            "5.3.3 Вывести все заявки со статусом approved",
            "Одобренные заявки",
            Arrays.asList("Номер заявки", "Тип визы", "Статус", "Консульский сбор"),
            (VisaApplicationDto dto) -> Arrays.asList(
                    dto.getApplicationNumber(),
                    dto.getVisaType(),
                    dto.getApplicationStatus(),
                    dto.getConsularFee()
            )
    ),

    QUERY_5_3_4_VISA_APPS_SORTED_BY_DATE(
            "visa-applications",
            "5.3.4-visa-apps-sorted-by-date",
            "5.3.4 Вывести заявки, отсортированные по дате подачи (сначала новые)",
            "Заявки по дате",
            Arrays.asList("Номер заявки", "Дата подачи", "Тип визы"),
            (VisaApplicationDto dto) -> Arrays.asList(
                    dto.getApplicationNumber(),
                    dto.getApplicationDate(),
                    dto.getVisaType()
            )
    ),

    QUERY_5_3_5_VISA_APPS_BY_NUMBER(
            "visa-applications",
            "5.3.5-visa-apps-by-number",
            "5.3.5 Вывести все заявки, номер которых содержит 2024-01",
            "Заявки за январь 2024",
            Arrays.asList("Номер заявки", "Дата подачи", "Тип визы"),
            (VisaApplicationDto dto) -> Arrays.asList(
                    dto.getApplicationNumber(),
                    dto.getApplicationDate(),
                    dto.getVisaType()
            )
    ),

    QUERY_5_3_6_VISA_APPS_WITH_DOCS_INNER(
            "visa-applications",
            "5.3.6-visa-apps-with-docs-inner",
            "5.3.6 Вывести заявки и приложенные документы (INNER JOIN)",
            "Заявки с документами",
            Arrays.asList("Номер заявки", "Организация", "Дата выдачи документа"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    QUERY_5_3_7_VISA_APPS_WITH_DOCS_LEFT(
            "visa-applications",
            "5.3.7-visa-apps-with-docs-left",
            "5.3.7 Вывести заявки и связанные документы (LEFT JOIN)",
            "Все заявки с документами",
            Arrays.asList("Номер заявки", "Организация"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1]
            )
    ),

    QUERY_5_3_8_DOCS_WITH_VISA_APPS_RIGHT(
            "visa-applications",
            "5.3.8-docs-with-visa-apps-right",
            "5.3.8 Вывести все документы и соответствующие заявки (RIGHT JOIN)",
            "Все документы с заявками",
            Arrays.asList("Номер заявки", "Организация"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1]
            )
    ),

    QUERY_5_3_9_VISA_APPS_DOCS_FULL(
            "visa-applications",
            "5.3.9-visa-apps-docs-full",
            "5.3.9 Вывести все заявки и все документы (FULL JOIN)",
            "Все заявки и все документы",
            Arrays.asList("Номер заявки", "Организация"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1]
            )
    ),

    QUERY_5_3_10_VISA_APPS_DOCS_CROSS(
            "visa-applications",
            "5.3.10-visa-apps-docs-cross",
            "5.3.10 Вывести все комбинации заявок и организаций (CROSS JOIN, LIMIT 15)",
            "Комбинации заявок и организаций",
            Arrays.asList("Номер заявки", "Организация"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1]
            )
    ),

    // ==================== ЗАПРОСЫ 5.4 ДЛЯ ЗАПИСЕЙ (appointments) ====================

    QUERY_5_4_1_APPOINTMENTS_BASIC(
            "appointments",
            "5.4.1-appointments-basic",
            "5.4.1 Вывести все записи на прием с датой, временем и номером окна",
            "Основные данные записей",
            Arrays.asList("Дата", "Время", "Номер окна"),
            (AppointmentDto dto) -> Arrays.asList(
                    dto.getAppointmentDate(),
                    dto.getAppointmentTime(),
                    dto.getWindowNumber()
            )
    ),

    QUERY_5_4_2_APPOINTMENTS_SCHEDULE(
            "appointments",
            "5.4.2-appointments-schedule",
            "5.4.2 Вывести расписание приемов",
            "Расписание",
            Arrays.asList("Дата", "Время", "Номер окна", "Тип"),
            (AppointmentDto dto) -> Arrays.asList(
                    dto.getAppointmentDate(),
                    dto.getAppointmentTime(),
                    dto.getWindowNumber(),
                    dto.getAppointmentType()
            )
    ),

    QUERY_5_4_3_APPOINTMENTS_PRIMARY(
            "appointments",
            "5.4.3-appointments-primary",
            "5.4.3 Вывести записи на прием с типом Первичная подача",
            "Первичные подачи",
            Arrays.asList("Дата", "Время", "Номер окна", "Тип"),
            (AppointmentDto dto) -> Arrays.asList(
                    dto.getAppointmentDate(),
                    dto.getAppointmentTime(),
                    dto.getWindowNumber(),
                    dto.getAppointmentType()
            )
    ),

    QUERY_5_4_4_APPOINTMENTS_SORTED(
            "appointments",
            "5.4.4-appointments-sorted",
            "5.4.4 Вывести записи на прием, отсортированные по дате и времени",
            "Записи по дате и времени",
            Arrays.asList("Дата", "Время", "Номер окна"),
            (AppointmentDto dto) -> Arrays.asList(
                    dto.getAppointmentDate(),
                    dto.getAppointmentTime(),
                    dto.getWindowNumber()
            )
    ),

    QUERY_5_4_5_APPOINTMENTS_WITH_NOTES(
            "appointments",
            "5.4.5-appointments-with-notes",
            "5.4.5 Найти все записи, в примечаниях которых есть слово документ",
            "Записи с упоминанием документа",
            Arrays.asList("Дата", "Заметки", "Тип"),
            (AppointmentDto dto) -> Arrays.asList(
                    dto.getAppointmentDate(),
                    dto.getEmployeeNotes(),
                    dto.getAppointmentType()
            )
    ),

    // ==================== ЗАПРОСЫ 5.5 ДЛЯ ДОКУМЕНТОВ (applicant-documents) ====================

    QUERY_5_5_1_DOCUMENTS_BASIC(
            "applicant-documents",
            "5.5.1-documents-basic",
            "5.5.1 Вывести все документы (организация, дата выдачи, срок действия)",
            "Основные данные документов",
            Arrays.asList("Организация", "Дата выдачи", "Срок действия"),
            (ApplicantDocumentDto dto) -> Arrays.asList(
                    dto.getIssuingOrganization(),
                    dto.getIssueDate(),
                    dto.getValidityPeriod()
            )
    ),

    QUERY_5_5_2_DOCUMENTS_INFO(
            "applicant-documents",
            "5.5.2-documents-info",
            "5.5.2 Вывести информацию о документах заявителей",
            "Информация о документах",
            Arrays.asList("Организация", "Дата выдачи", "Срок действия", "Обязательный"),
            (ApplicantDocumentDto dto) -> Arrays.asList(
                    dto.getIssuingOrganization(),
                    dto.getIssueDate(),
                    dto.getValidityPeriod(),
                    dto.getMandatory()
            )
    ),

    QUERY_5_5_3_DOCUMENTS_MANDATORY(
            "applicant-documents",
            "5.5.3-documents-mandatory",
            "5.5.3 Вывести все обязательные документы",
            "Обязательные документы",
            Arrays.asList("ID", "Приглашение", "Дата выдачи", "Срок", "Обязательный", "Организация", "Предыдущий въезд"),
            (ApplicantDocumentDto dto) -> Arrays.asList(
                    dto.getId(),
                    dto.getInvitationAvailable(),
                    dto.getIssueDate(),
                    dto.getValidityPeriod(),
                    dto.getMandatory(),
                    dto.getIssuingOrganization(),
                    dto.getPreviousEntry()
            )
    ),

    QUERY_5_5_4_DOCUMENTS_SORTED_BY_DATE(
            "applicant-documents",
            "5.5.4-documents-sorted-by-date",
            "5.5.4 Вывести документы, отсортированные по дате выдачи",
            "Документы по дате",
            Arrays.asList("Организация", "Дата выдачи", "Срок действия"),
            (ApplicantDocumentDto dto) -> Arrays.asList(
                    dto.getIssuingOrganization(),
                    dto.getIssueDate(),
                    dto.getValidityPeriod()
            )
    ),

    QUERY_5_5_5_DOCUMENTS_OOO(
            "applicant-documents",
            "5.5.5-documents-ooo",
            "5.5.5 Вывести все документы, выданные организациями, содержащими ООО",
            "Документы от ООО",
            Arrays.asList("Организация", "Дата выдачи"),
            (ApplicantDocumentDto dto) -> Arrays.asList(
                    dto.getIssuingOrganization(),
                    dto.getIssueDate()
            )
    ),

    // ==================== ЗАПРОСЫ 5.6 ДЛЯ ВИЗ (visas) ====================

    QUERY_5_6_1_VISAS_BASIC(
            "visas",
            "5.6.1-visas-basic",
            "5.6.1 Вывести все выданные визы (номер, тип, даты выдачи и окончания)",
            "Основные данные виз",
            Arrays.asList("Номер", "Тип", "Дата выдачи", "Дата окончания"),
            (VisaDto dto) -> Arrays.asList(
                    dto.getNumber(),
                    dto.getType(),
                    dto.getIssueDate(),
                    dto.getExpiryDate()
            )
    ),

    QUERY_5_6_2_VISAS_DETAILS(
            "visas",
            "5.6.2-visas-details",
            "5.6.2 Вывести реквизиты выданных виз",
            "Реквизиты виз",
            Arrays.asList("Номер", "Тип", "Дата выдачи", "Дата окончания", "Кол-во въездов"),
            (VisaDto dto) -> Arrays.asList(
                    dto.getNumber(),
                    dto.getType(),
                    dto.getIssueDate(),
                    dto.getExpiryDate(),
                    dto.getNumberOfEntries()
            )
    ),

    QUERY_5_6_3_VISAS_MULTIPLE_ENTRY(
            "visas",
            "5.6.3-visas-multiple-entry",
            "5.6.3 Вывести все визы с количеством въездов больше 1",
            "Мультивизы",
            Arrays.asList("Номер", "Тип", "Кол-во въездов", "Дата окончания"),
            (VisaDto dto) -> Arrays.asList(
                    dto.getNumber(),
                    dto.getType(),
                    dto.getNumberOfEntries(),
                    dto.getExpiryDate()
            )
    ),

    QUERY_5_6_4_VISAS_SORTED_BY_EXPIRY(
            "visas",
            "5.6.4-visas-sorted-by-expiry",
            "5.6.4 Вывести визы, отсортированные по сроку действия (по убыванию)",
            "Визы по сроку действия",
            Arrays.asList("Номер", "Тип", "Дата выдачи", "Дата окончания"),
            (VisaDto dto) -> Arrays.asList(
                    dto.getNumber(),
                    dto.getType(),
                    dto.getIssueDate(),
                    dto.getExpiryDate()
            )
    ),

    QUERY_5_6_5_VISAS_BY_NUMBER(
            "visas",
            "5.6.5-visas-by-number",
            "5.6.5 Вывести визы, номер которых начинается на 90909",
            "Визы с номером 90909",
            Arrays.asList("Номер", "Тип", "Дата выдачи"),
            (VisaDto dto) -> Arrays.asList(
                    dto.getNumber(),
                    dto.getType(),
                    dto.getIssueDate()
            )
    ),

    // ==================== ЗАПРОСЫ 6 (СЛОЖНЫЕ) ====================

    QUERY_6_1_COUNTRIES_STATS(
            "complex",
            "6.1-countries-stats",
            "6.1 Найти страны, где количество заявителей превышает среднее значение, и вывести данные о самом молодом и самом старшем заявителе",
            "Статистика по странам",
            Arrays.asList("Страна", "Количество", "Самый молодой", "Самый старший", "Среднее по странам"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2], data[3], data[4]
            )
    ),

    QUERY_6_2_EMPLOYEES_ABOVE_AVG(
            "complex",
            "6.2-employees-above-avg",
            "6.2 Найти сотрудников, которые обработали заявок больше среднего и работали с заявками с положительным сбором",
            "Сотрудники выше среднего",
            Arrays.asList("Фамилия", "Имя", "Отдел", "Обработано заявок", "Среднее по сотрудникам"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2], data[3], data[4]
            )
    ),

    QUERY_6_3_VISA_TYPES_ABOVE_AVG(
            "complex",
            "6.3-visa-types-above-avg",
            "6.3 Найти типы виз из списка (Туристическая, Деловая, Рабочая), у которых сумма сборов больше средней",
            "Типы виз выше среднего",
            Arrays.asList("Тип визы", "Количество", "Сумма сборов", "Средний сбор", "Общее среднее"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2], data[3], data[4]
            )
    ),

    QUERY_6_4_APPOINTMENT_TYPES_IN_RANGE(
            "complex",
            "6.4-appointment-types-in-range",
            "6.4 Найти типы приемов с количеством записей от 2 до 5 и статистику за март 2024",
            "Типы приемов в диапазоне",
            Arrays.asList("Тип приема", "Всего записей", "Записей в марте"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    ),

    QUERY_6_5_ORGS_ABOVE_AVG(
            "complex",
            "6.5-orgs-above-avg",
            "6.5 Найти организации со средним сроком документов выше общего, имеющие документы с приглашением",
            "Организации выше среднего",
            Arrays.asList("Организация", "Всего документов", "Средний срок", "С приглашением", "С предыдущим въездом", "Общий средний срок"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2], data[3], data[4], data[5]
            )
    ),

    QUERY_6_6_VISA_TYPES_ANALYSIS(
            "complex",
            "6.6-visa-types-analysis",
            "6.6 Найти типы виз со средним количеством въездов больше 1, исключив тип 'B'",
            "Анализ типов виз",
            Arrays.asList("Тип визы", "Количество", "Среднее число въездов"),
            (Object[] data) -> Arrays.asList(
                    data[0], data[1], data[2]
            )
    );

    private final String entity;           // applicants, appointments, visas, etc.
    private final String queryName;        // уникальное имя запроса
    private final String displayName;       // для отображения пользователю
    private final String description;       // описание запроса
    private final List<String> headers;     // заголовки для Excel
    private final Function<?, List<Object>> rowMapper; // маппер для строки Excel

    /**
     * Получить полный путь для запроса
     */
    public String getFullPath() {
        return "/api/export/" + entity + "/" + queryName;
    }

    /**
     * Поиск запроса по entity и queryName
     */
    public static SpecialQueryEnum findByPath(String entity, String queryName) {
        return Arrays.stream(values())
                .filter(q -> q.entity.equals(entity) && q.queryName.equals(queryName))
                .findFirst()
                .orElse(null);
    }

    /**
     * Получить все запросы для конкретной сущности
     */
    public static List<SpecialQueryEnum> getQueriesForEntity(String entity) {
        return Arrays.stream(values())
                .filter(q -> q.entity.equals(entity))
                .collect(Collectors.toList());
    }

    /**
     * Вспомогательный метод для вычисления возраста
     */
    private static Integer calculateAge(LocalDate birthDate) {
        if (birthDate == null) return null;
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    @SuppressWarnings("unchecked")
    public <T> Function<T, List<Object>> getTypedRowMapper() {
        return (Function<T, List<Object>>) rowMapper;
    }
}