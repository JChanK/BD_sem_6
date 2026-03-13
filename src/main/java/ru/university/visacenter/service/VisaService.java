package ru.university.visacenter.service;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import ru.university.visacenter.filter.VisaFilter;
import ru.university.visacenter.model.Visa;
import ru.university.visacenter.repository.VisaRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class VisaService extends BaseService<Visa, VisaFilter> {

    private final VisaRepository visaRepository;

    @Override
    protected VisaRepository getRepository() {
        return visaRepository;
    }

    @Override
    protected Specification<Visa> buildSpecification(VisaFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getType() != null && !filter.getType().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("type"), filter.getType()));
            }

            if (filter.getIssueDateFrom() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("issueDate"), filter.getIssueDateFrom()
                ));
            }

            if (filter.getIssueDateTo() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("issueDate"), filter.getIssueDateTo()
                ));
            }

            if (filter.getNumberOfEntries() != null) {
                predicates.add(criteriaBuilder.equal(root.get("numberOfEntries"), filter.getNumberOfEntries()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    protected void cleanDependencies(Integer id) {
        log.info("У visas нет зависимостей");
    }

    // 5.6.1 Все визы (уже есть в getAll)

    // 5.6.2 Реквизиты (уже есть в getAll)

    // 5.6.3 Визы с количеством въездов больше 1
    public List<Visa> findByNumberOfEntriesGreaterThanOne() {
        log.info("Поиск виз с количеством въездов больше 1");
        Specification<Visa> spec = (root, query, cb) ->
                cb.greaterThan(root.get("numberOfEntries"), 1);
        return visaRepository.findAll((Sort) spec);
    }

    // 5.6.4 Визы по сроку действия (по убыванию)
    public List<Visa> findAllSortedByExpiryDateDesc() {
        log.info("Получение всех виз, отсортированных по сроку действия (по убыванию)");
        return visaRepository.findAll(Sort.by(Sort.Direction.DESC, "expiryDate"));
    }

    // 5.6.5 Визы с номером начинающимся на 90909
    public List<Visa> findByNumberStartingWith90909() {
        log.info("Поиск виз с номером начинающимся на 90909");
        Specification<Visa> spec = (root, query, cb) ->
                cb.like(root.get("number"), "90909%");
        return visaRepository.findAll((Sort) spec);
    }

    // 6.6 Типы виз анализ
    public List<Object[]> getVisaTypesAnalysis() {
        log.info("Выполнение запроса 6.6: анализ типов виз");
        return visaRepository.getVisaTypesAnalysis();
    }
}