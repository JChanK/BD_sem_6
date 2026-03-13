package ru.university.visacenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.university.visacenter.model.Appointment;
import ru.university.visacenter.model.Visa;

import java.util.List;

@Repository
public interface VisaRepository extends
        JpaRepository<Visa, Integer>,
        JpaSpecificationExecutor<Appointment> {

    // 6.6 Типы виз анализ
    @Query(value = "SELECT " +
            "    type, " +
            "    COUNT(*) as count, " +
            "    AVG(number_of_entries) as avg_entries " +
            "FROM visa_center.visas " +
            "WHERE type != 'B' " +
            "GROUP BY type " +
            "HAVING AVG(number_of_entries) > 1", nativeQuery = true)
    List<Object[]> getVisaTypesAnalysis();

    List<Visa> findByInputApplicationId(Integer id);
}
