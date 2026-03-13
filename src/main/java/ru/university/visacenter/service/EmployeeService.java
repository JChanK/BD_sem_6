package ru.university.visacenter.service;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ru.university.visacenter.filter.EmployeeFilter;
import ru.university.visacenter.model.Appointment;
import ru.university.visacenter.model.Employee;
import ru.university.visacenter.model.VisaApplication;
import ru.university.visacenter.repository.AppointmentRepository;
import ru.university.visacenter.repository.EmployeeRepository;
import ru.university.visacenter.repository.VisaApplicationRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService extends BaseService<Employee, EmployeeFilter> {

    private final EmployeeRepository employeeRepository;
    private final VisaApplicationService visaApplicationService;
    private final AppointmentService appointmentService;

    private final VisaApplicationRepository visaApplicationRepository;
    private final AppointmentRepository appointmentRepository;

    @Override
    protected EmployeeRepository getRepository() {
        return employeeRepository;
    }

    @Override
    protected Specification<Employee> buildSpecification(EmployeeFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getLastName() != null && !filter.getLastName().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("lastName")),
                        "%" + filter.getLastName().toLowerCase() + "%"
                ));
            }

            if (filter.getPosition() != null && !filter.getPosition().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("position")),
                        "%" + filter.getPosition().toLowerCase() + "%"
                ));
            }

            if (filter.getDepartment() != null && !filter.getDepartment().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("department")),
                        "%" + filter.getDepartment().toLowerCase() + "%"
                ));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    protected void cleanDependencies(Integer id) {
        log.info("Очистка зависимостей для сотрудника ID: {}", id);

        List<Appointment> appointments = appointmentRepository.findByEmployeeId(id);
        for (Appointment apt : appointments) {
            appointmentService.delete(apt.getId());
        }

        List<VisaApplication> visaApps = visaApplicationRepository.findByEmployeeId(id);
        for (VisaApplication va : visaApps) {
            visaApplicationService.delete(va.getId());
        }
    }

    // 5.2.1 Все сотрудники (уже есть в getAll)

    // 5.2.2 Сотрудники консульского отдела
    public List<Employee> findByConsularDepartment() {
        log.info("Поиск сотрудников консульского отдела");
        Specification<Employee> spec = (root, query, cb) ->
                cb.equal(root.get("department"), "Консульский отдел");
        return employeeRepository.findAll((Sort) spec);
    }

    // 5.2.3 Сотрудники по должности
    public List<Employee> findAllSortedByPosition() {
        log.info("Получение всех сотрудников, отсортированных по должности");
        return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, "position"));
    }

    // 5.2.4 То же что и 5.2.3

    // 5.2.5 Сотрудники с номером Velcom
    public List<Employee> findByTelephoneVelcom() {
        log.info("Поиск сотрудников с номером +37529");
        Specification<Employee> spec = (root, query, cb) ->
                cb.like(root.get("telephone"), "+37529%");
        return employeeRepository.findAll((Sort) spec);
    }

    // 5.2.6 Сотрудники и их приемы
    public List<Object[]> findEmployeesWithAppointments() {
        log.info("Выполнение запроса 5.2.6: сотрудники и их приемы");
        return employeeRepository.findEmployeesWithAppointments();
    }

    // 5.2.7 Сотрудники и обработанные визы
    public List<Object[]> findEmployeesWithVisas() {
        log.info("Выполнение запроса 5.2.7: сотрудники и обработанные визы");
        return employeeRepository.findEmployeesWithVisas();
    }

    // 5.2.8 Визы и ответственные сотрудники
    public List<Object[]> findVisasWithEmployees() {
        log.info("Выполнение запроса 5.2.8: визы и ответственные сотрудники");
        return employeeRepository.findVisasWithEmployees();
    }

    // 5.2.9 Все сотрудники и все визы
    public List<Object[]> findAllEmployeesAndVisas() {
        log.info("Выполнение запроса 5.2.9: все сотрудники и все визы");
        return employeeRepository.findAllEmployeesAndVisas();
    }

    // 5.2.10 Комбинации сотрудников и виз
    public List<Object[]> findEmployeesVisasCross() {
        log.info("Выполнение запроса 5.2.10: комбинации сотрудников и виз");
        return employeeRepository.findEmployeesVisasCross();
    }
}