package ru.university.visacenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import ru.university.visacenter.model.Appointment;
import ru.university.visacenter.model.Employee;

import java.util.List;

public interface EmployeeRepository extends
        JpaRepository<Employee, Integer>,
        JpaSpecificationExecutor<Appointment> {

    // 5.2.6 Сотрудники и их приемы
    @Query("SELECT e.lastName, e.firstName, ap.appointmentDate, ap.appointmentType " +
            "FROM Employee e " +
            "LEFT JOIN Appointment ap ON e.id = ap.employeeId")
    List<Object[]> findEmployeesWithAppointments();

    // 5.2.7 Сотрудники и обработанные визы
    @Query("SELECT e.lastName, e.firstName, v.number " +
            "FROM Employee e " +
            "LEFT JOIN VisaApplication va ON e.id = va.employeeId " +
            "LEFT JOIN Visa v ON va.id = v.inputApplicationId")
    List<Object[]> findEmployeesWithVisas();

    // 5.2.8 Визы и ответственные сотрудники
    @Query("SELECT e.lastName, e.firstName, v.number " +
            "FROM Employee e " +
            "RIGHT JOIN VisaApplication va ON e.id = va.employeeId " +
            "RIGHT JOIN Visa v ON va.id = v.inputApplicationId")
    List<Object[]> findVisasWithEmployees();

    // 5.2.9 Все сотрудники и все визы
    @Query("SELECT e.lastName, e.firstName, v.number " +
            "FROM Employee e " +
            "FULL JOIN VisaApplication va ON e.id = va.employeeId " +
            "FULL JOIN Visa v ON va.id = v.inputApplicationId")
    List<Object[]> findAllEmployeesAndVisas();

    // 5.2.10 Комбинации сотрудников и виз (CROSS JOIN)
    @Query(value = "SELECT e.last_name, e.first_name, v.number " +
            "FROM visa_center.employees e " +
            "CROSS JOIN visa_center.visas v " +
            "LIMIT 15", nativeQuery = true)
    List<Object[]> findEmployeesVisasCross();

    // 6.2 Сотрудники выше среднего
    @Query(value = "SELECT " +
            "    e.last_name, " +
            "    e.first_name, " +
            "    e.department, " +
            "    COUNT(va.id) as applications_processed, " +
            "    (SELECT ROUND(AVG(app_count), 2) " +
            "     FROM (SELECT COUNT(va2.id) as app_count " +
            "           FROM visa_center.employees e2 " +
            "           LEFT JOIN visa_center.visa_applications va2 ON e2.id = va2.employee_id " +
            "           GROUP BY e2.id) emp_stats) as avg_applications " +
            "FROM visa_center.employees e " +
            "JOIN visa_center.visa_applications va ON e.id = va.employee_id " +
            "WHERE EXISTS (SELECT 1 FROM visa_center.visa_applications va3 " +
            "              WHERE va3.employee_id = e.id AND va3.consular_fee > 0) " +
            "GROUP BY e.id, e.last_name, e.first_name, e.department " +
            "HAVING COUNT(va.id) > (SELECT AVG(app_count) " +
            "                      FROM (SELECT COUNT(va2.id) as app_count " +
            "                            FROM visa_center.employees e2 " +
            "                            LEFT JOIN visa_center.visa_applications va2 ON e2.id = va2.employee_id " +
            "                            GROUP BY e2.id) emp_stats) " +
            "ORDER BY applications_processed DESC", nativeQuery = true)
    List<Object[]> getEmployeesAboveAverage();
}
