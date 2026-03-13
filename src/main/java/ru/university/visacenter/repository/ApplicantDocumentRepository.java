package ru.university.visacenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.university.visacenter.model.ApplicantDocument;
import ru.university.visacenter.model.Appointment;

import java.util.List;

@Repository
public interface ApplicantDocumentRepository extends
        JpaRepository<ApplicantDocument, Integer>,
        JpaSpecificationExecutor<Appointment> {

    // 6.5 Организации выше среднего
    @Query(value = "WITH org_stats AS ( " +
            "    SELECT " +
            "        issuing_organization, " +
            "        COUNT(*) as total_documents, " +
            "        AVG(validity_period) as avg_validity, " +
            "        SUM(CASE WHEN invitation_available = true THEN 1 ELSE 0 END) as with_invitation, " +
            "        SUM(CASE WHEN previous_entry = true THEN 1 ELSE 0 END) as with_previous_entry " +
            "    FROM visa_center.applicant_documents " +
            "    GROUP BY issuing_organization " +
            "    HAVING SUM(CASE WHEN invitation_available = true THEN 1 ELSE 0 END) > 0 " +
            ") " +
            "SELECT " +
            "    issuing_organization, " +
            "    total_documents, " +
            "    avg_validity, " +
            "    with_invitation, " +
            "    with_previous_entry, " +
            "    (SELECT AVG(validity_period) FROM visa_center.applicant_documents) as overall_avg_validity " +
            "FROM org_stats " +
            "WHERE avg_validity > (SELECT AVG(validity_period) FROM visa_center.applicant_documents) " +
            "UNION " +
            "SELECT " +
            "    'ИТОГО' as issuing_organization, " +
            "    COUNT(*) as total_documents, " +
            "    AVG(validity_period) as avg_validity, " +
            "    SUM(CASE WHEN invitation_available = true THEN 1 ELSE 0 END) as with_invitation, " +
            "    SUM(CASE WHEN previous_entry = true THEN 1 ELSE 0 END) as with_previous_entry, " +
            "    AVG(validity_period) as overall_avg_validity " +
            "FROM visa_center.applicant_documents " +
            "ORDER BY avg_validity DESC", nativeQuery = true)
    List<Object[]> getOrganizationsAboveAverage();
}
