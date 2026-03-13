package ru.university.visacenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import ru.university.visacenter.model.Appointment;
import ru.university.visacenter.model.VisaApplication;

import java.util.List;

public interface VisaApplicationRepository extends
        JpaRepository<VisaApplication, Integer>,
        JpaSpecificationExecutor<Appointment> {

    // 5.3.6 INNER JOIN
    @Query("SELECT va.applicationNumber, ad.issuingOrganization, ad.issueDate " +
            "FROM VisaApplication va " +
            "JOIN ApplicationDocument appDoc ON va.id = appDoc.k1 " +
            "JOIN ApplicantDocument ad ON appDoc.k2 = ad.id")
    List<Object[]> findVisaAppsWithDocsInner();

    // 5.3.7 LEFT JOIN
    @Query("SELECT va.applicationNumber, ad.issuingOrganization " +
            "FROM VisaApplication va " +
            "LEFT JOIN ApplicationDocument appDoc ON va.id = appDoc.k1 " +
            "LEFT JOIN ApplicantDocument ad ON appDoc.k2 = ad.id")
    List<Object[]> findVisaAppsWithDocsLeft();

    // 5.3.8 RIGHT JOIN
    @Query("SELECT va.applicationNumber, ad.issuingOrganization " +
            "FROM VisaApplication va " +
            "RIGHT JOIN ApplicationDocument appDoc ON va.id = appDoc.k1 " +
            "RIGHT JOIN ApplicantDocument ad ON appDoc.k2 = ad.id")
    List<Object[]> findDocsWithVisaAppsRight();

    // 5.3.9 FULL JOIN
    @Query("SELECT va.applicationNumber, ad.issuingOrganization " +
            "FROM VisaApplication va " +
            "FULL JOIN ApplicationDocument appDoc ON va.id = appDoc.k1 " +
            "FULL JOIN ApplicantDocument ad ON appDoc.k2 = ad.id")
    List<Object[]> findAllVisaAppsAndDocs();

    // 5.3.10 CROSS JOIN
    @Query(value = "SELECT va.application_number, ad.issuing_organization " +
            "FROM visa_center.visa_applications va " +
            "CROSS JOIN visa_center.applicant_documents ad " +
            "LIMIT 15", nativeQuery = true)
    List<Object[]> findVisaAppsDocsCross();

    // 6.3 Типы виз выше среднего
    @Query(value = "SELECT " +
            "    visa_type, " +
            "    COUNT(*) as applications_count, " +
            "    SUM(consular_fee) as total_fee, " +
            "    AVG(consular_fee) as avg_fee, " +
            "    (SELECT AVG(total_fee_by_type) " +
            "     FROM (SELECT SUM(consular_fee) as total_fee_by_type " +
            "           FROM visa_center.visa_applications " +
            "           GROUP BY visa_type) types) as overall_avg_fee " +
            "FROM visa_center.visa_applications " +
            "WHERE visa_type IN ('Туристическая', 'Деловая', 'Рабочая') " +
            "GROUP BY visa_type " +
            "HAVING SUM(consular_fee) > (SELECT AVG(total_fee_by_type) " +
            "                           FROM (SELECT SUM(consular_fee) as total_fee_by_type " +
            "                                 FROM visa_center.visa_applications " +
            "                                 GROUP BY visa_type) types) " +
            "ORDER BY total_fee DESC", nativeQuery = true)
    List<Object[]> getVisaTypesAboveAverage();

    List<VisaApplication> findByApplicantId(Integer id);

    List<VisaApplication> findByEmployeeId(Integer id);
}
