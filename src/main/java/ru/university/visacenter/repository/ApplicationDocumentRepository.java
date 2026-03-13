package ru.university.visacenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.university.visacenter.model.ApplicationDocument;
import ru.university.visacenter.model.Appointment;

import java.util.List;

public interface ApplicationDocumentRepository extends
        JpaRepository<ApplicationDocument, Integer>,
        JpaSpecificationExecutor<Appointment> {

    List<ApplicationDocument> findByK1(Integer id);

    List<ApplicationDocument> findByK2(Integer id);
}
