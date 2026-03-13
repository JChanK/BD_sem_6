package ru.university.visacenter.filter;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "Параметры фильтрации заявок на визу")
public class VisaApplicationFilter extends BaseFilter {

    @Schema(description = "Тип визы", example = "Tourist")
    private String visaType;

    @Schema(description = "Статус заявки", example = "pending")
    private String applicationStatus;

    @Schema(description = "Статус оплаты", example = "paid")
    private String paymentStatus;

    @Schema(description = "Дата подачи с", example = "2024-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate applicationDateFrom;

    @Schema(description = "Дата подачи по", example = "2024-12-31")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate applicationDateTo;

    @Schema(description = "ID заявителя", example = "1")
    private Integer applicantId;
}