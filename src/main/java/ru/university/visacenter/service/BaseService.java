package ru.university.visacenter.service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.university.visacenter.filter.BaseFilter;

import java.util.List;

public abstract class BaseService<T, F extends BaseFilter> {

    protected abstract JpaRepository<T, Integer> getRepository();

    @SuppressWarnings("unchecked")
    protected JpaSpecificationExecutor<T> getSpecificationExecutor() {
        if (getRepository() instanceof JpaSpecificationExecutor) {
            return (JpaSpecificationExecutor<T>) getRepository();
        }
        throw new UnsupportedOperationException("Repository does not support specifications");
    }

    protected abstract Specification<T> buildSpecification(F filter);

    protected Sort buildSort(F filter) {
        if (filter.getSortDirection().equalsIgnoreCase("desc")) {
            return Sort.by(filter.getSortBy()).descending();
        }
        return Sort.by(filter.getSortBy()).ascending();
    }

    public List<T> getAll() {
        return getRepository().findAll();
    }

    public T getById(Integer id) {
        return getRepository().findById(id)
                .orElseThrow(() -> new RuntimeException("Entity with ID " + id + " not found"));
    }

    public T create(T entity) {
        return getRepository().save(entity);
    }

    public T update(Integer id, T entity) {
        if (!getRepository().existsById(id)) {
            throw new RuntimeException("Entity with ID " + id + " not found");
        }
        try {
            entity.getClass().getMethod("setId", Integer.class).invoke(entity, id);
        } catch (Exception e) {
            throw new RuntimeException("Could not set ID", e);
        }
        return getRepository().save(entity);
    }

    public void delete(Integer id) {
        T entity = getRepository().findById(id)
                .orElseThrow(() -> new RuntimeException(
                        getEntityName() + " с ID " + id + " не найден"
                ));

        // Очищаем все зависимости перед удалением
        cleanDependencies(id);

        try {
            getRepository().delete(entity);
            //log.info("Удалена запись {} с ID: {}", getEntityName(), id);
        } catch (DataIntegrityViolationException e) {
            //log.error("Ошибка при удалении {} с ID {}: {}", getEntityName(), id, e.getMessage());
            throw new RuntimeException(
                    "Не удалось удалить запись. Возможно, есть скрытые зависимости: " + e.getMessage()
            );
        }
    }

    /**
     * Получить имя сущности для сообщений об ошибках
     */
    protected String getEntityName() {
        // По умолчанию берём из класса
        String simpleName = this.getClass().getSimpleName();
        return simpleName.replace("Service", "");
    }

    /**
     * Очистка зависимостей перед удалением.
     * Переопределяется в каждом сервисе
     */
    protected void cleanDependencies(Integer id) {
        // По умолчанию ничего не делаем
    }

    public List<T> filter(F filter) {
        Specification<T> spec = buildSpecification(filter);
        Sort sort = buildSort(filter);
        return getSpecificationExecutor().findAll(spec, sort);
    }

    public Page<T> filterWithPagination(F filter) {
        Specification<T> spec = buildSpecification(filter);
        Sort sort = buildSort(filter);
        Pageable pageable = PageRequest.of(filter.getPage(), filter.getSize(), sort);
        return getSpecificationExecutor().findAll(spec, pageable);
    }
}