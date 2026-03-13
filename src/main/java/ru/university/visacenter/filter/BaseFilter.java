package ru.university.visacenter.filter;

import lombok.Data;

@Data
public class BaseFilter {
    private Integer page = 0;
    private Integer size = 100;
    private String sortBy = "id";
    private String sortDirection = "asc";
}