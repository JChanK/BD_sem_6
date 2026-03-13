package ru.university.visacenter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class VisaApplicationDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    private LocalDate applicationDate;
    private String visaType;
    private String applicationStatus;
    private BigDecimal consularFee;
    private String applicationNumber;
    private String paymentStatus;
    private Integer employeeId;
    private Integer applicantId;
}
