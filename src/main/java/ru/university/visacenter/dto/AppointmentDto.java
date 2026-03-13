package ru.university.visacenter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    private Integer windowNumber;
    private String employeeNotes;
    private String applicationStatus;
    private String appointmentType;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private Integer employeeId;
    private Integer applicantId;
}
