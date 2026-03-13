package ru.university.visacenter.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Entity
@Table(name = "applicant_documents", schema = "visa_center")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Документ заявителя")
public class ApplicantDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Идентификатор документа", example = "1")
    private Integer id;

    @NotNull(message = "Наличие приглашения обязательно")
    @Column(name = "invitation_available", nullable = false)
    @Schema(description = "Наличие приглашения", example = "true")
    private Boolean invitationAvailable = false;

    @NotNull(message = "Дата выдачи обязательна")
    @PastOrPresent(message = "Дата выдачи не может быть в будущем")
    @Column(name = "issue_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Дата выдачи документа", example = "2023-01-15")
    private LocalDate issueDate;

    @NotNull(message = "Срок действия обязателен")
    @Positive(message = "Срок действия должен быть положительным")
    @Column(name = "validity_period", nullable = false)
    @Schema(description = "Срок действия в месяцах", example = "120")
    private Integer validityPeriod;

    @NotNull(message = "Обязательность документа должна быть указана")
    @Column(name = "mandatory", nullable = false)
    @Schema(description = "Обязательность документа", example = "true")
    private Boolean mandatory = true;

    @NotBlank(message = "Организация, выдавшая документ, обязательна")
    @Size(max = 255)
    @Column(name = "issuing_organization", nullable = false, length = 255)
    @Schema(description = "Организация, выдавшая документ", example = "РУВД")
    private String issuingOrganization;

    @NotNull(message = "Информация о предыдущем въезде обязательна")
    @Column(name = "previous_entry", nullable = false)
    @Schema(description = "Предыдущий въезд", example = "false")
    private Boolean previousEntry = false;
}
