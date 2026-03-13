package ru.university.visacenter.filter;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "Параметры фильтрации документов заявителей")
public class ApplicantDocumentFilter extends BaseFilter {

    @Schema(description = "Дата выдачи", example = "2025-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate issueDate;

}
