package ru.university.visacenter.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LoginRequest {

    @Schema(description = "Имя пользователя",
            defaultValue = "admin")
    private String username;

    @Schema(description = "Пароль",
            defaultValue = "admin123")
    private String password;
}
