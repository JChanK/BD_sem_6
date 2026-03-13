package ru.university.visacenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.university.visacenter.model.Appointment;

import java.util.List;

@Repository
public interface AppointmentRepository extends
        JpaRepository<Appointment, Integer>,
        JpaSpecificationExecutor<Appointment> {

    // 6.4 Типы приемов в диапазоне
    @Query(value = "WITH appointment_stats AS ( " +
            "    SELECT " +
            "        appointment_type, " +
            "        COUNT(*) as total_count, " +
            "        SUM(CASE WHEN appointment_date >= '2024-03-01' AND appointment_date < '2024-04-01' THEN 1 ELSE 0 END) as march_count " +
            "    FROM visa_center.appointments " +
            "    GROUP BY appointment_type " +
            ") " +
            "SELECT " +
            "    appointment_type, " +
            "    total_count, " +
            "    march_count " +
            "FROM appointment_stats " +
            "WHERE total_count BETWEEN 2 AND 5 " +
            "ORDER BY total_count DESC", nativeQuery = true)
    List<Object[]> getAppointmentTypesInRange();

    List<Appointment> findByApplicantId(Integer id);

    List<Appointment> findByEmployeeId(Integer id);
}
