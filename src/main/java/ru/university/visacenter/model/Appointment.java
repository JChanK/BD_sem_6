package ru.university.visacenter.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointments", schema = "visa_center")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Идентификатор записи", example = "1")
    private Integer id;

    @NotNull(message = "Номер окна обязателен")
    @Positive(message = "Номер окна должен быть положительным")
    @Column(name = "window_number", nullable = false)
    @Schema(description = "Номер окна приёма", example = "5")
    private Integer windowNumber;

    @Column(name = "employee_notes", columnDefinition = "TEXT")
    @Schema(description = "Заметки сотрудника", example = "Требуется дополнительная проверка документов")
    private String employeeNotes;

    @NotBlank(message = "Статус заявки обязателен")
    @Size(max = 50)
    @Column(name = "application_status", nullable = false, length = 50)
    @Schema(description = "Статус заявки", example = "scheduled",
            allowableValues = {"scheduled", "completed", "cancelled", "in_progress"})
    private String applicationStatus = "scheduled";

    @NotBlank(message = "Тип приёма обязателен")
    @Size(max = 50)
    @Column(name = "appointment_type", nullable = false, length = 50)
    @Schema(description = "Тип приёма", example = "visa_submission",
            allowableValues = {"visa_submission", "document_verification", "consultation", "visa_issuance"})
    private String appointmentType;

    @NotNull(message = "Дата приёма обязательна")
    @FutureOrPresent(message = "Дата приёма не может быть в прошлом")
    @Column(name = "appointment_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Дата приёма", example = "2024-03-15")
    private LocalDate appointmentDate;

    @NotNull(message = "Время приёма обязательно")
    @Column(name = "appointment_time", nullable = false)
    @JsonFormat(pattern = "HH:mm:ss")
    @Schema(description = "Время приёма", example = "10:00:00")
    private LocalTime appointmentTime;

    @NotNull(message = "ID сотрудника обязателен")
    @Column(name = "employee_id", nullable = false)
    @Schema(description = "ID сотрудника, проводящего приём", example = "1")
    private Integer employeeId;

    @NotNull(message = "ID заявителя обязателен")
    @Column(name = "applicant_id", nullable = false)
    @Schema(description = "ID заявителя", example = "1")
    private Integer applicantId;

    // Связи с другими сущностями
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", insertable = false, updatable = false)
    @Schema(hidden = true)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applicant_id", insertable = false, updatable = false)
    @Schema(hidden = true)
    private Applicant applicant;
}