package ru.university.visacenter.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "Ответ с токеном аутентификации")
public class LoginResponse {

    @Schema(description = "JWT токен для доступа к API")
    private String token;

    @Schema(description = "Тип токена", example = "Bearer")
    private String type = "Bearer";

    @Schema(description = "ID пользователя")
    private Integer id;

    @Schema(description = "Имя пользователя")
    private String username;

    @Schema(description = "Email")
    private String email;

    @Schema(description = "Роли пользователя")
    private List<String> roles;

    @Schema(description = "Флаг суперпользователя")
    private Boolean isSuperuser;

    public LoginResponse(String token, Integer id, String username,
                         String email, List<String> roles, Boolean isSuperuser) {
        this.token = token;
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
        this.isSuperuser = isSuperuser;
    }
}