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
@Table(name = "applicants", schema = "visa_center")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Applicant  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Идентификатор заявителя", example = "1")
    private Integer id;

    @NotBlank(message = "Фамилия обязательна")
    @Size(max = 100)
    @Column(name = "last_name", nullable = false, length = 100)
    @Schema(description = "Фамилия заявителя", example = "Иванов")
    private String lastName;

    @NotBlank(message = "Имя обязательно")
    @Size(max = 100)
    @Column(name = "first_name", nullable = false, length = 100)
    @Schema(description = "Имя заявителя", example = "Иван")
    private String firstName;

    @Size(max = 100)
    @Column(name = "middle_name", length = 100)
    @Schema(description = "Отчество заявителя", example = "Иванович")
    private String middleName;

    @NotNull(message = "Дата рождения обязательна")
    @Past(message = "Дата рождения должна быть в прошлом")
    @Column(name = "date_of_birth", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Дата рождения", example = "1990-01-15")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Гражданство обязательно")
    @Size(max = 100)
    @Column(name = "citizenship", nullable = false, length = 100)
    @Schema(description = "Гражданство заявителя", example = "Республика Беларусь")
    private String citizenship;

    @NotBlank(message = "Номер документа обязателен")
    @Size(max = 50)
    @Column(name = "document_number", nullable = false, length = 50)
    @Schema(description = "Серия и номер паспорта", example = "MP1234567")
    private String documentNumber;

    @Email(message = "Некорректный email")
    @Size(max = 255)
    @Column(name = "email", length = 255)
    @Schema(description = "Email заявителя", example = "ivanov@example.com")
    private String email;

    @Size(max = 20)
    @Column(name = "telephone", length = 20)
    @Schema(description = "Телефон заявителя", example = "+375(44)1234567")
    private String telephone;
}