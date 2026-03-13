package ru.university.visacenter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EmployeeDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    private String firstName;
    private String lastName;
    private String middleName;
    private String position;
    private String email;
    private String telephone;
    private String passportNumber;
    private String department;
}
