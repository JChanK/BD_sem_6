package ru.university.visacenter.filter;

import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "Параметры фильтрации сотрудников")
public class EmployeeFilter extends BaseFilter {

    @Schema(description = "Имя", example = "Петр")
    private String firstName;

    @Schema(description = "Фамилия", example = "Петров")
    private String lastName;

    @Schema(description = "Отчество", example = "Петрович")
    private String middleName;

    @Schema(description = "Должность", example = "Специалист")
    private String position;

    @Schema(description = "Отдел", example = "Визовый отдел")
    private String department;
}