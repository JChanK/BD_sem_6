package ru.university.visacenter.service;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ru.university.visacenter.filter.ApplicantDocumentFilter;
import ru.university.visacenter.mapper.ApplicantDocumentMapper;
import ru.university.visacenter.model.ApplicantDocument;
import ru.university.visacenter.model.ApplicationDocument;
import ru.university.visacenter.repository.ApplicantDocumentRepository;
import ru.university.visacenter.repository.ApplicationDocumentRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicantDocumentService extends BaseService<ApplicantDocument, ApplicantDocumentFilter>{

    private final ApplicantDocumentRepository applicantDocumentRepository;
    private final ApplicationDocumentRepository applicationDocumentRepository;

    private final ApplicationDocumentService applicationDocumentService;

    @Override
    protected ApplicantDocumentRepository getRepository() {
        return applicantDocumentRepository;
    }

    @Override
    protected Specification<ApplicantDocument> buildSpecification(ApplicantDocumentFilter filter){
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if(filter.getIssueDate() != null){
            predicates.add(criteriaBuilder.lessThan(root.get("issueDate"), filter.getIssueDate()));}

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    protected void cleanDependencies(Integer id) {
        log.info("Очистка зависимостей для документа ID: {}", id);

        List<ApplicationDocument> appDocs = applicationDocumentRepository.findByK2(id);
        for (ApplicationDocument ad : appDocs) {
            applicationDocumentService.delete(ad.getId());
        }
    }

    // 5.5.1 Все документы (уже есть в getAll)

    // 5.5.2 Информация о документах (уже есть в getAll)

    // 5.5.3 Обязательные документы
    public List<ApplicantDocument> findByMandatory() {
        log.info("Поиск обязательных документов");
        Specification<ApplicantDocument> spec = (root, query, cb) ->
                cb.isTrue(root.get("mandatory"));
        return applicantDocumentRepository.findAll((Sort) spec);
    }

    // 5.5.4 Документы по дате выдачи
    public List<ApplicantDocument> findAllSortedByIssueDate() {
        log.info("Получение всех документов, отсортированных по дате выдачи");
        return applicantDocumentRepository.findAll(Sort.by(Sort.Direction.ASC, "issueDate"));
    }

    // 5.5.5 Документы от организаций с "ООО"
    public List<ApplicantDocument> findByIssuingOrganizationContainingOOO() {
        log.info("Поиск документов от организаций содержащих 'ООО'");
        Specification<ApplicantDocument> spec = (root, query, cb) ->
                cb.like(root.get("issuingOrganization"), "%ООО%");
        return applicantDocumentRepository.findAll((Sort) spec);
    }

    // 6.5 Организации выше среднего
    public List<Object[]> getOrganizationsAboveAverage() {
        log.info("Выполнение запроса 6.5: организации со сроком документов выше среднего");
        return applicantDocumentRepository.getOrganizationsAboveAverage();
    }
}
