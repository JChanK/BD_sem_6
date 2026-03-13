package ru.university.visacenter.service;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ru.university.visacenter.filter.AppointmentFilter;
import ru.university.visacenter.model.Appointment;
import ru.university.visacenter.repository.AppointmentRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentService extends BaseService<Appointment, AppointmentFilter> {

    private final AppointmentRepository appointmentRepository;

    @Override
    protected AppointmentRepository getRepository() {
        return appointmentRepository;
    }

    @Override
    protected Specification<Appointment> buildSpecification(AppointmentFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getAppointmentType() != null && !filter.getAppointmentType().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("appointmentType"), filter.getAppointmentType()));
            }

            if (filter.getApplicationStatus() != null && !filter.getApplicationStatus().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("applicationStatus"), filter.getApplicationStatus()));
            }

            if (filter.getDateFrom() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("appointmentDate"), filter.getDateFrom()));
            }

            if (filter.getDateTo() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("appointmentDate"), filter.getDateTo()));
            }

            if (filter.getEmployeeId() != null) {
                predicates.add(criteriaBuilder.equal(root.get("employeeId"), filter.getEmployeeId()));
            }

            if (filter.getApplicantId() != null) {
                predicates.add(criteriaBuilder.equal(root.get("applicantId"), filter.getApplicantId()));
            }

            if (filter.getWindowNumber() != null) {
                predicates.add(criteriaBuilder.equal(root.get("windowNumber"), filter.getWindowNumber()));
            }

            if (filter.getEmployeeNotes() != null && !filter.getEmployeeNotes().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("employeeNotes"), filter.getEmployeeNotes()));
            }


            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    protected void cleanDependencies(Integer id) {
        // У записей на приём нет зависимостей
        log.info("У appointments нет зависимостей");
    }

    // 5.4.1 Все записи (уже есть в getAll)

    // 5.4.2 Расписание (уже есть в getAll)

    // 5.4.3 Записи с типом "Первичная подача"
    public List<Appointment> findByPrimarySubmission() {
        log.info("Поиск записей с типом Первичная подача");
        Specification<Appointment> spec = (root, query, cb) ->
                cb.equal(root.get("appointmentType"), "Первичная подача");
        return appointmentRepository.findAll(spec);
    }

    // 5.4.4 Записи по дате и времени
    public List<Appointment> findAllSortedByDateTime() {
        log.info("Получение всех записей, отсортированных по дате и времени");
        return appointmentRepository.findAll(
                Sort.by(Sort.Direction.ASC, "appointmentDate")
                        .and(Sort.by(Sort.Direction.ASC, "appointmentTime"))
        );
    }

    // 5.4.5 Записи с заметками содержащими "документ"
    public List<Appointment> findByNotesContainingDocument() {
        log.info("Поиск записей с заметками содержащими 'документ'");
        Specification<Appointment> spec = (root, query, cb) ->
                cb.like(cb.lower(root.get("employeeNotes")), "%документ%");
        return appointmentRepository.findAll(spec);
    }

    // 6.4 Типы приемов в диапазоне
    public List<Object[]> getAppointmentTypesInRange() {
        log.info("Выполнение запроса 6.4: типы приемов от 2 до 5 записей");
        return appointmentRepository.getAppointmentTypesInRange();
    }
}