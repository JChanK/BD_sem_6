package ru.university.visacenter.service;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ru.university.visacenter.filter.ApplicationDocumentFilter;
import ru.university.visacenter.model.ApplicationDocument;
import ru.university.visacenter.repository.ApplicationDocumentRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicationDocumentService extends BaseService<ApplicationDocument, ApplicationDocumentFilter> {
    
    private final ApplicationDocumentRepository applicationDocumentRepository;

    @Override
    protected ApplicationDocumentRepository getRepository() {
        return applicationDocumentRepository;
    }

    @Override
    protected Specification<ApplicationDocument> buildSpecification(ApplicationDocumentFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    protected void cleanDependencies(Integer id) {
        log.info("У application_documents нет зависимостей");
    }

}
