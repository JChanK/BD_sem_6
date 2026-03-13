package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.university.visacenter.dto.EmployeeDto;
import ru.university.visacenter.filter.EmployeeFilter;
import ru.university.visacenter.mapper.EmployeeMapper;
import ru.university.visacenter.model.Employee;
import ru.university.visacenter.service.EmployeeService;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/api/employees")
@Tag(name = "Сотрудники", description = "Управление сотрудниками в визовом центре")
public class EmployeeController extends BaseController<Employee, EmployeeDto, EmployeeFilter> {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    @Override
    protected EmployeeService getService() {
        return employeeService;
    }

    @Override
    protected EmployeeMapper getMapper() {
        return employeeMapper;
    }

    // ==================== СПЕЦИАЛЬНЫЕ ЗАПРОСЫ 5.2 ====================

    @GetMapping("/special/5.2.1/employees-all")
    @Operation(summary = "5.2.1 Вывести список всех сотрудников с ФИО, должностью и отделом")
    public ResponseEntity<List<Object[]>> getQuery5_2_1() {
        log.info("Выполнение запроса 5.2.1: все сотрудники");
        List<Employee> employees = employeeService.getAll();
        List<Object[]> result = employees.stream()
                .map(e -> new Object[]{
                        e.getLastName(),
                        e.getFirstName(),
                        e.getMiddleName(),
                        e.getPosition(),
                        e.getDepartment()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.2.2/employees-consular")
    @Operation(summary = "5.2.2 Вывести всех сотрудников из консульского отдела")
    public ResponseEntity<List<Object[]>> getQuery5_2_2() {
        log.info("Выполнение запроса 5.2.2: сотрудники консульского отдела");
        List<Employee> employees = employeeService.findByConsularDepartment();
        List<Object[]> result = employees.stream()
                .map(e -> new Object[]{
                        e.getId(),
                        e.getLastName(),
                        e.getFirstName(),
                        e.getMiddleName(),
                        e.getPosition(),
                        e.getTelephone(),
                        e.getEmail(),
                        e.getPassportNumber(),
                        e.getDepartment()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.2.3/employees-sorted-by-position")
    @Operation(summary = "5.2.3 Вывести всех сотрудников, отсортированных по должности")
    public ResponseEntity<List<Object[]>> getQuery5_2_3() {
        log.info("Выполнение запроса 5.2.3: сотрудники по должностям");
        List<Employee> employees = employeeService.findAllSortedByPosition();
        List<Object[]> result = employees.stream()
                .map(e -> new Object[]{
                        e.getLastName(),
                        e.getFirstName(),
                        e.getPosition()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.2.4/employees-position-sort")
    @Operation(summary = "5.2.4 Вывести всех сотрудников, отсортированных по должности")
    public ResponseEntity<List<Object[]>> getQuery5_2_4() {
        log.info("Выполнение запроса 5.2.4: сотрудники по должностям");
        List<Employee> employees = employeeService.findAllSortedByPosition();
        List<Object[]> result = employees.stream()
                .map(e -> new Object[]{
                        e.getLastName(),
                        e.getFirstName(),
                        e.getPosition()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.2.5/employees-velcom")
    @Operation(summary = "5.2.5 Вывести всех сотрудников, у которых номер телефона начинается на +37529")
    public ResponseEntity<List<Object[]>> getQuery5_2_5() {
        log.info("Выполнение запроса 5.2.5: сотрудники с номером Velcom");
        List<Employee> employees = employeeService.findByTelephoneVelcom();
        List<Object[]> result = employees.stream()
                .map(e -> new Object[]{
                        e.getLastName(),
                        e.getFirstName(),
                        e.getTelephone()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.2.6/employees-with-appointments")
    @Operation(summary = "5.2.6 Вывести всех сотрудников и выданные ими визы (через appointments)")
    public ResponseEntity<List<Object[]>> getQuery5_2_6() {
        log.info("Выполнение запроса 5.2.6: сотрудники и их приемы");
        return ResponseEntity.ok(employeeService.findEmployeesWithAppointments());
    }

    @GetMapping("/special/5.2.7/employees-with-visas")
    @Operation(summary = "5.2.7 Вывести всех сотрудников и обработанные ими визы")
    public ResponseEntity<List<Object[]>> getQuery5_2_7() {
        log.info("Выполнение запроса 5.2.7: сотрудники и выданные визы");
        return ResponseEntity.ok(employeeService.findEmployeesWithVisas());
    }

    @GetMapping("/special/5.2.8/visas-with-employees")
    @Operation(summary = "5.2.8 Вывести все визы и ответственных сотрудников")
    public ResponseEntity<List<Object[]>> getQuery5_2_8() {
        log.info("Выполнение запроса 5.2.8: визы и сотрудники");
        return ResponseEntity.ok(employeeService.findVisasWithEmployees());
    }

    @GetMapping("/special/5.2.9/employees-visas-full")
    @Operation(summary = "5.2.9 Вывести всех сотрудников и все визы")
    public ResponseEntity<List<Object[]>> getQuery5_2_9() {
        log.info("Выполнение запроса 5.2.9: все сотрудники и все визы");
        return ResponseEntity.ok(employeeService.findAllEmployeesAndVisas());
    }

    @GetMapping("/special/5.2.10/employees-visas-cross")
    @Operation(summary = "5.2.10 Вывести все комбинации сотрудников и типов виз")
    public ResponseEntity<List<Object[]>> getQuery5_2_10() {
        log.info("Выполнение запроса 5.2.10: комбинации сотрудников и виз");
        return ResponseEntity.ok(employeeService.findEmployeesVisasCross());
    }
}
