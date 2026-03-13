package ru.university.visacenter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.university.visacenter.filter.BaseFilter;
import ru.university.visacenter.service.BaseService;
import ru.university.visacenter.mapper.BaseMapper;
import jakarta.validation.Valid;
import ru.university.visacenter.service.ExcelExportService;
import java.util.List;

public abstract class BaseController<T, D, F extends BaseFilter> {

    protected abstract BaseService<T, F> getService();
    protected abstract BaseMapper<T, D> getMapper();

    @Autowired
    private ExcelExportService exportService;

    @GetMapping
    public ResponseEntity<List<D>> getAll() {
        List<T> entities = getService().getAll();
        return ResponseEntity.ok(getMapper().toDtoList(entities));
    }

    @GetMapping("/{id}")
    public ResponseEntity<D> getById(@PathVariable Integer id) {
        T entity = getService().getById(id);
        return ResponseEntity.ok(getMapper().toDto(entity));
    }

    @PostMapping("/filter")
    public ResponseEntity<List<D>> filter(@RequestBody F filter) {
        List<T> entities = getService().filter(filter);
        return ResponseEntity.ok(getMapper().toDtoList(entities));
    }

    @PostMapping("/filter/paginated")
    public ResponseEntity<Page<D>> filterPaginated(@RequestBody F filter) {
        Page<T> entityPage = getService().filterWithPagination(filter);
        Page<D> dtoPage = entityPage.map(getMapper()::toDto);
        return ResponseEntity.ok(dtoPage);
    }

    @PostMapping
    public ResponseEntity<D> create(@Valid @RequestBody D dto) {
        T entity = getMapper().toEntity(dto);
        T saved = getService().create(entity);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(getMapper().toDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<D> update(@PathVariable Integer id, @Valid @RequestBody D dto) {
        T entity = getMapper().toEntity(dto);
        T updated = getService().update(id, entity);
        return ResponseEntity.ok(getMapper().toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        getService().delete(id);
        return ResponseEntity.noContent().build();
    }
}