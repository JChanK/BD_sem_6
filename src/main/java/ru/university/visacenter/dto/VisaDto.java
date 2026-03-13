package ru.university.visacenter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class VisaDto {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    private String number;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String purposeOfIssue;
    private Integer numberOfEntries;
    private String type;
    private Integer inputApplicationId;
}
