package ru.university.visacenter.filter;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "Параметры фильтрации виз")
public class VisaFilter extends BaseFilter {

    @Schema(description = "Тип визы", example = "Tourist")
    private String type;

    @Schema(description = "Дата выдачи с", example = "2024-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate issueDateFrom;

    @Schema(description = "Дата выдачи по", example = "2024-12-31")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate issueDateTo;

    @Schema(description = "Количество въездов", example = "1")
    private Integer numberOfEntries;
}