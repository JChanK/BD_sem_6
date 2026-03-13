package ru.university.visacenter.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "employees", schema = "visa_center")
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Идентификатор сотрудника", example = "1")
    private Integer id;

    @NotBlank(message = "Фамилия обязательна")
    @Size(max = 100)
    @Column(name = "last_name", nullable = false, length = 100)
    @Schema(description = "Фамилия сотрудника", example = "Петров")
    private String lastName;

    @NotBlank(message = "Имя обязательно")
    @Size(max = 100)
    @Column(name = "first_name", nullable = false, length = 100)
    @Schema(description = "Имя сотрудника", example = "Петр")
    private String firstName;

    @Size(max = 100)
    @Column(name = "middle_name", length = 100)
    @Schema(description = "Отчество сотрудника", example = "Петрович")
    private String middleName;

    @NotBlank(message = "Должность обязательна")
    @Size(max = 100)
    @Column(name = "position", nullable = false, length = 100)
    @Schema(description = "Должность сотрудника", example = "Специалист визового отдела")
    private String position;

    @NotBlank(message = "Телефон обязателен")
    @Size(max = 20)
    @Column(name = "telephone", nullable = false, length = 20)
    @Schema(description = "Телефон сотрудника", example = "+375(29)1234567")
    private String telephone;

    @NotBlank(message = "Email обязателен")
    @Email(message = "Некорректный email")
    @Size(max = 255)
    @Column(name = "email", nullable = false, length = 255)
    @Schema(description = "Email сотрудника", example = "petrov@example.com")
    private String email;

    @NotBlank(message = "Номер паспорта обязателен")
    @Size(max = 50)
    @Column(name = "passport_number", nullable = false, length = 50)
    @Schema(description = "Номер паспорта сотрудника", example = "MP6543210")
    private String passportNumber;

    @NotBlank(message = "Отдел обязателен")
    @Size(max = 100)
    @Column(name = "department", nullable = false, length = 100)
    @Schema(description = "Отдел работы сотрудника", example = "Визовый отдел")
    private String department;
}