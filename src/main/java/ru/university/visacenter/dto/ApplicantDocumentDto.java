package ru.university.visacenter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ApplicantDocumentDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    private Boolean invitationAvailable;
    private LocalDate issueDate;
    private Integer validityPeriod;
    private Boolean mandatory;
    private String issuingOrganization;
    private Boolean previousEntry;
}
