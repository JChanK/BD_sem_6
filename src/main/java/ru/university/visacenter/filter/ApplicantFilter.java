package ru.university.visacenter.filter;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "Параметры фильтрации заявителей")
public class ApplicantFilter extends BaseFilter {

    @Schema(description = "Фамилия", example = "Иванов")
    private String lastName;

    @Schema(description = "Имя", example = "Иван")
    private String firstName;

    @Schema(description = "Гражданство", example = "РФ")
    private String citizenship;

    @Schema(description = "Дата рождения с", example = "1990-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirthFrom;

    @Schema(description = "Дата рождения по", example = "2000-12-31")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirthTo;
}