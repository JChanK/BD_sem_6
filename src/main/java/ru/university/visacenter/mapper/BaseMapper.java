package ru.university.visacenter.mapper;

import java.util.List;
import java.util.stream.Collectors;

public interface BaseMapper<T, D> {

    D toDto(T entity);

    T toEntity(D dto);

    default List<D> toDtoList(List<T> entities) {
        return entities.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    default List<T> toEntityList(List<D> dtos) {
        return dtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}