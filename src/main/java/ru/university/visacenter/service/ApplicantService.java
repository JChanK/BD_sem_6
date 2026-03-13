package ru.university.visacenter.service;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ru.university.visacenter.filter.ApplicantFilter;
import ru.university.visacenter.model.Applicant;
import ru.university.visacenter.model.Appointment;
import ru.university.visacenter.model.VisaApplication;
import ru.university.visacenter.repository.ApplicantRepository;
import ru.university.visacenter.repository.AppointmentRepository;
import ru.university.visacenter.repository.VisaApplicationRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicantService extends BaseService<Applicant, ApplicantFilter> {

    private final ApplicantRepository applicantRepository;
    private final VisaApplicationService visaApplicationService;

    private final AppointmentService appointmentService;

    private final AppointmentRepository appointmentRepository;
    private final VisaApplicationRepository visaApplicationRepository;


    @Override
    protected ApplicantRepository getRepository() {
        return applicantRepository;
    }

    @Override
    protected Specification<Applicant> buildSpecification(ApplicantFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getLastName() != null && !filter.getLastName().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("lastName")),
                        "%" + filter.getLastName().toLowerCase() + "%"
                ));
            }

            if (filter.getFirstName() != null && !filter.getFirstName().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("firstName")),
                        "%" + filter.getFirstName().toLowerCase() + "%"
                ));
            }

            if (filter.getCitizenship() != null && !filter.getCitizenship().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("citizenship")),
                        "%" + filter.getCitizenship().toLowerCase() + "%"
                ));
            }

            if (filter.getDateOfBirthFrom() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("dateOfBirth"), filter.getDateOfBirthFrom()
                ));
            }

            if (filter.getDateOfBirthTo() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("dateOfBirth"), filter.getDateOfBirthTo()
                ));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    protected void cleanDependencies(Integer id) {
        log.info("Очистка зависимостей для заявителя ID: {}", id);

        // 1. Удаляем все записи на приём этого заявителя
        List<Appointment> appointments = appointmentRepository.findByApplicantId(id);
        for (Appointment apt : appointments) {
            appointmentService.delete(apt.getId());
        }

        // 2. Удаляем все визовые заявки этого заявителя
        List<VisaApplication> visaApps = visaApplicationRepository.findByApplicantId(id);
        for (VisaApplication va : visaApps) {
            visaApplicationService.delete(va.getId());
        }

        log.info("Зависимости для заявителя ID {} очищены", id);
    }

    // 5.1.1 Все заявители (уже есть в getAll)

    // 5.1.2 Контактные данные (уже есть в getAll)

    // 5.1.3 Заявители из Беларуси
    public List<Applicant> findByCitizenshipBelarus() {
        log.info("Поиск заявителей из Беларуси");
        Specification<Applicant> spec = (root, query, cb) ->
                cb.equal(root.get("citizenship"), "Республика Беларусь");
        return applicantRepository.findAll(spec);
    }

    // 5.1.4 Заявители по алфавиту
    public List<Applicant> findAllSortedByLastName() {
        log.info("Получение всех заявителей, отсортированных по фамилии");
        return applicantRepository.findAll(Sort.by(Sort.Direction.ASC, "lastName"));
    }

    // 5.1.5 Заявители с Gmail
    public List<Applicant> findByGmail() {
        log.info("Поиск заявителей с email на gmail.com");
        Specification<Applicant> spec = (root, query, cb) ->
                cb.like(cb.lower(root.get("email")), "%@gmail.com");
        return applicantRepository.findAll(spec);
    }

    // 5.1.6 Заявители с записями (INNER JOIN) - возвращает Object[] для сложных данных
    public List<Object[]> findApplicantsWithAppointmentsInner() {
        log.info("Выполнение запроса 5.1.6: заявители с записями (INNER JOIN)");
        return applicantRepository.findApplicantsWithAppointmentsInner();
    }

    // 5.1.7 Заявители с записями (LEFT JOIN)
    public List<Object[]> findApplicantsWithAppointmentsLeft() {
        log.info("Выполнение запроса 5.1.7: заявители с записями (LEFT JOIN)");
        return applicantRepository.findApplicantsWithAppointmentsLeft();
    }

    // 5.1.8 Записи с заявителями (RIGHT JOIN)
    public List<Object[]> findAppointmentsWithApplicantsRight() {
        log.info("Выполнение запроса 5.1.8: записи с заявителями (RIGHT JOIN)");
        return applicantRepository.findAppointmentsWithApplicantsRight();
    }

    // 5.1.9 Заявители и записи (FULL JOIN)
    public List<Object[]> findApplicantsAppointmentsFull() {
        log.info("Выполнение запроса 5.1.9: заявители и записи (FULL JOIN)");
        return applicantRepository.findApplicantsAppointmentsFull();
    }

    // 5.1.10 Комбинации заявителей и окон (CROSS JOIN)
    public List<Object[]> findApplicantsAppointmentsCross() {
        log.info("Выполнение запроса 5.1.10: комбинации заявителей и окон (CROSS JOIN)");
        return applicantRepository.findApplicantsAppointmentsCross();
    }
}