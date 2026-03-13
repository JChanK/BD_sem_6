package ru.university.visacenter.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "visa_applications", schema = "visa_center")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Заявка на визу")
public class VisaApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Идентификатор заявки", example = "1")
    private Integer id;

    @Column(name = "application_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Дата подачи заявки", example = "2024-03-01")
    private LocalDate applicationDate;

    @NotBlank(message = "Тип визы обязателен")
    @Size(max = 50)
    @Column(name = "visa_type", nullable = false, length = 50)
    @Schema(description = "Тип визы", example = "Tourist")
    private String visaType;

    @NotBlank(message = "Статус заявки обязателен")
    @Size(max = 50)
    @Column(name = "application_status", nullable = false, length = 50)
    @Schema(description = "Статус заявки", example = "pending")
    private String applicationStatus = "pending";

    @NotNull(message = "Консульский сбор обязателен")
    @DecimalMin(value = "0.0")
    @Column(name = "consular_fee", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Консульский сбор", example = "35.00")
    private BigDecimal consularFee = BigDecimal.ZERO;

    @NotBlank(message = "Номер заявки обязателен")
    @Size(max = 50)
    @Column(name = "application_number", nullable = false, length = 50, unique = true)
    @Schema(description = "Номер заявки", example = "VA-2024-000123")
    private String applicationNumber;

    @NotBlank(message = "Статус оплаты обязателен")
    @Size(max = 20)
    @Column(name = "payment_status", nullable = false, length = 20)
    @Schema(description = "Статус оплаты", example = "paid")
    private String paymentStatus = "unpaid";

    @NotNull(message = "ID сотрудника обязателен")
    @Column(name = "employee_id", nullable = false)
    @Schema(description = "ID сотрудника", example = "1")
    private Integer employeeId;

    @NotNull(message = "ID заявителя обязателен")
    @Column(name = "applicant_id", nullable = false)
    @Schema(description = "ID заявителя", example = "1")
    private Integer applicantId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", insertable = false, updatable = false)
    @Schema(hidden = true)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applicant_id", insertable = false, updatable = false)
    @Schema(hidden = true)
    private Applicant applicant;
}