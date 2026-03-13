package ru.university.visacenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.university.visacenter.model.Applicant;
import java.util.List;

@Repository
public interface ApplicantRepository extends
        JpaRepository<Applicant, Integer>,
        JpaSpecificationExecutor<Applicant> {  // Должен быть Applicant, не Appointment!

    // 5.1.6 INNER JOIN
    @Query("SELECT a.lastName, a.firstName, ap.appointmentDate, ap.appointmentType " +
            "FROM Applicant a " +
            "INNER JOIN Appointment ap ON a.id = ap.applicantId")
    List<Object[]> findApplicantsWithAppointmentsInner();

    // 5.1.7 LEFT JOIN
    @Query("SELECT a.lastName, a.firstName, ap.appointmentDate " +
            "FROM Applicant a " +
            "LEFT JOIN Appointment ap ON a.id = ap.applicantId")
    List<Object[]> findApplicantsWithAppointmentsLeft();

    // 5.1.8 RIGHT JOIN
    @Query("SELECT a.lastName, a.firstName, ap.appointmentDate " +
            "FROM Applicant a " +
            "RIGHT JOIN Appointment ap ON a.id = ap.applicantId")
    List<Object[]> findAppointmentsWithApplicantsRight();

    // 5.1.9 FULL JOIN (через два запроса, т.к. JPQL не поддерживает FULL JOIN)
    @Query("SELECT a.lastName, a.firstName, ap.appointmentDate " +
            "FROM Applicant a " +
            "LEFT JOIN Appointment ap ON a.id = ap.applicantId " +
            "UNION " +
            "SELECT a.lastName, a.firstName, ap.appointmentDate " +
            "FROM Appointment ap " +
            "LEFT JOIN Applicant a ON a.id = ap.applicantId " +
            "WHERE a.id IS NULL")
    List<Object[]> findApplicantsAppointmentsFull();

    // 5.1.10 CROSS JOIN с LIMIT
    @Query(value = "SELECT a.last_name, a.first_name, ap.window_number " +
            "FROM visa_center.applicants a " +
            "CROSS JOIN visa_center.appointments ap " +
            "LIMIT 15", nativeQuery = true)
    List<Object[]> findApplicantsAppointmentsCross();

    // 6.1 Статистика по странам
    @Query(value = "SELECT " +
            "    citizenship as country, " +
            "    COUNT(*) as applicant_count, " +
            "    MAX(date_of_birth) as youngest_applicant, " +
            "    MIN(date_of_birth) as oldest_applicant, " +
            "    (SELECT AVG(country_count) " +
            "     FROM (SELECT COUNT(*) as country_count " +
            "           FROM visa_center.applicants " +
            "           GROUP BY citizenship) countries) as avg_country_applicants " +
            "FROM visa_center.applicants " +
            "GROUP BY citizenship " +
            "HAVING COUNT(*) > (SELECT AVG(country_count) " +
            "                   FROM (SELECT COUNT(*) as country_count " +
            "                         FROM visa_center.applicants " +
            "                         GROUP BY citizenship) countries) " +
            "ORDER BY applicant_count DESC", nativeQuery = true)
    List<Object[]> getCountryStatistics();
}
