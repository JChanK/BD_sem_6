
package ru.university.visacenter.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "application_documents", schema = "visa_center")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Связь заявки с документами")
public class ApplicationDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Идентификатор связи", example = "1")
    private Integer id;

    @NotNull(message = "ID заявки обязателен")
    @Column(name = "k1", nullable = false)
    @Schema(description = "ID заявки на визу", example = "1")
    private Integer k1;

    @NotNull(message = "ID документа обязателен")
    @Column(name = "k2", nullable = false)
    @Schema(description = "ID документа заявителя", example = "1")
    private Integer k2;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "k1", insertable = false, updatable = false)
    @Schema(hidden = true)
    private VisaApplication visaApplication;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "k2", insertable = false, updatable = false)
    @Schema(hidden = true)
    private ApplicantDocument applicantDocument;
}
