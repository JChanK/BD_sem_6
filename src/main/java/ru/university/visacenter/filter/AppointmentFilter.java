package ru.university.visacenter.filter;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "Параметры фильтрации записей на приём")
public class AppointmentFilter extends BaseFilter {

    @Schema(description = "Тип приёма", example = "Выдача паспорта")
    private String appointmentType;

    @Schema(description = "Статус заявки", example = "В обработке")
    private String applicationStatus;

    @Schema(description = "Дата начала периода", example = "2024-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateFrom;

    @Schema(description = "Дата окончания периода", example = "2024-12-31")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateTo;

    @Schema(description = "ID сотрудника", example = "1")
    private Integer employeeId;

    @Schema(description = "ID заявителя", example = "1")
    private Integer applicantId;

    @Schema(description = "Номер окна", example = "5")
    private Integer windowNumber;

    @Schema(description = "Заметки сотрудника", example = "Нет билета")
    private String employeeNotes;
}