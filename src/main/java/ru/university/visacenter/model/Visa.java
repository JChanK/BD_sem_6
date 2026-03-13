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
@Table(name = "visas", schema = "visa_center")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Выданная виза")
public class Visa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Идентификатор визы", example = "1")
    private Integer id;

    @NotBlank(message = "Номер визы обязателен")
    @Size(max = 50)
    @Column(name = "number", nullable = false, length = 50, unique = true)
    @Schema(description = "Номер визы", example = "RUS-2024-001234")
    private String number;

    @NotNull(message = "Дата выдачи обязательна")
    @PastOrPresent(message = "Дата выдачи не может быть в будущем")
    @Column(name = "issue_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Дата выдачи визы", example = "2024-03-15")
    private LocalDate issueDate;

    @NotNull(message = "Дата окончания обязательна")
    @Future(message = "Дата окончания должна быть в будущем")
    @Column(name = "expiry_date", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Дата окончания действия визы", example = "2025-03-15")
    private LocalDate expiryDate;

    @NotBlank(message = "Цель выдачи обязательна")
    @Size(max = 255)
    @Column(name = "purpose_of_issue", nullable = false, length = 255)
    @Schema(description = "Цель выдачи визы", example = "Туризм")
    private String purposeOfIssue;

    @NotNull(message = "Количество въездов обязательно")
    @Positive(message = "Количество въездов должно быть положительным")
    @Column(name = "number_of_entries", nullable = false)
    @Schema(description = "Количество въездов", example = "2")
    private Integer numberOfEntries = 1;

    @NotBlank(message = "Тип визы обязателен")
    @Size(max = 50)
    @Column(name = "type", nullable = false, length = 50)
    @Schema(description = "Тип визы", example = "Tourist")
    private String type;

    @NotNull(message = "ID заявки обязателен")
    @Column(name = "input_application_id", nullable = false)
    @Schema(description = "ID заявки на визу", example = "1")
    private Integer inputApplicationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "input_application_id", insertable = false, updatable = false)
    @Schema(hidden = true)
    private VisaApplication visaApplication;
}
