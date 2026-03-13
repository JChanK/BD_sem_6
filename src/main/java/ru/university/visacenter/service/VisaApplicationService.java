package ru.university.visacenter.service;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ru.university.visacenter.filter.VisaApplicationFilter;
import ru.university.visacenter.model.ApplicationDocument;
import ru.university.visacenter.model.Visa;
import ru.university.visacenter.model.VisaApplication;
import ru.university.visacenter.repository.ApplicationDocumentRepository;
import ru.university.visacenter.repository.VisaApplicationRepository;
import ru.university.visacenter.repository.VisaRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class VisaApplicationService extends BaseService<VisaApplication, VisaApplicationFilter> {

    private final VisaApplicationRepository visaApplicationRepository;
    private final VisaRepository visaRepository;
    private final VisaService visaService;
    private final ApplicationDocumentRepository applicationDocumentRepository;

    private final ApplicationDocumentService applicationDocumentService;

    @Override
    protected VisaApplicationRepository getRepository() {
        return visaApplicationRepository;
    }

    @Override
    protected Specification<VisaApplication> buildSpecification(VisaApplicationFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getVisaType() != null && !filter.getVisaType().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("visaType"), filter.getVisaType()));
            }

            if (filter.getApplicationStatus() != null && !filter.getApplicationStatus().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("applicationStatus"), filter.getApplicationStatus()));
            }

            if (filter.getPaymentStatus() != null && !filter.getPaymentStatus().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("paymentStatus"), filter.getPaymentStatus()));
            }

            if (filter.getApplicationDateFrom() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("applicationDate"), filter.getApplicationDateFrom()
                ));
            }

            if (filter.getApplicationDateTo() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("applicationDate"), filter.getApplicationDateTo()
                ));
            }

            if (filter.getApplicantId() != null) {
                predicates.add(criteriaBuilder.equal(root.get("applicantId"), filter.getApplicantId()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    protected void cleanDependencies(Integer id) {
        log.info("Очистка зависимостей для визовой заявки ID: {}", id);

        List<Visa> visas = visaRepository.findByInputApplicationId(id);
        for (Visa visa : visas) {
            visaService.delete(visa.getId());
        }

        List<ApplicationDocument> appDocs = applicationDocumentRepository.findByK1(id);
        for (ApplicationDocument ad : appDocs) {
            applicationDocumentService.delete(ad.getId());
        }
    }

    // 5.3.1 Все заявки (уже есть в getAll)

    // 5.3.2 Реквизиты (уже есть в getAll)

    // 5.3.3 Заявки со статусом approved
    public List<VisaApplication> findByStatusApproved() {
        log.info("Поиск заявок со статусом approved");
        Specification<VisaApplication> spec = (root, query, cb) ->
                cb.equal(root.get("applicationStatus"), "approved");
        return visaApplicationRepository.findAll((Sort) spec);
    }

    // 5.3.4 Заявки по дате (сначала новые)
    public List<VisaApplication> findAllSortedByDateDesc() {
        log.info("Получение всех заявок, отсортированных по дате (сначала новые)");
        return visaApplicationRepository.findAll(Sort.by(Sort.Direction.DESC, "applicationDate"));
    }

    // 5.3.5 Заявки с номером содержащим 2024-01
    public List<VisaApplication> findByApplicationNumberContaining202401() {
        log.info("Поиск заявок с номером содержащим 2024-01");
        Specification<VisaApplication> spec = (root, query, cb) ->
                cb.like(root.get("applicationNumber"), "%2024-01%");
        return visaApplicationRepository.findAll((Sort) spec);
    }

    // 5.3.6 Заявки с документами (INNER JOIN)
    public List<Object[]> findVisaAppsWithDocsInner() {
        log.info("Выполнение запроса 5.3.6: заявки с документами (INNER JOIN)");
        return visaApplicationRepository.findVisaAppsWithDocsInner();
    }

    // 5.3.7 Заявки с документами (LEFT JOIN)
    public List<Object[]> findVisaAppsWithDocsLeft() {
        log.info("Выполнение запроса 5.3.7: заявки с документами (LEFT JOIN)");
        return visaApplicationRepository.findVisaAppsWithDocsLeft();
    }

    // 5.3.8 Документы с заявками (RIGHT JOIN)
    public List<Object[]> findDocsWithVisaAppsRight() {
        log.info("Выполнение запроса 5.3.8: документы с заявками (RIGHT JOIN)");
        return visaApplicationRepository.findDocsWithVisaAppsRight();
    }

    // 5.3.9 Все заявки и все документы (FULL JOIN)
    public List<Object[]> findAllVisaAppsAndDocs() {
        log.info("Выполнение запроса 5.3.9: все заявки и все документы");
        return visaApplicationRepository.findAllVisaAppsAndDocs();
    }

    // 5.3.10 Комбинации заявок и организаций (CROSS JOIN)
    public List<Object[]> findVisaAppsDocsCross() {
        log.info("Выполнение запроса 5.3.10: комбинации заявок и организаций");
        return visaApplicationRepository.findVisaAppsDocsCross();
    }
}