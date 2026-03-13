package ru.university.visacenter.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import ru.university.visacenter.dto.auth.LoginRequest;
import ru.university.visacenter.dto.auth.LoginResponse;
import ru.university.visacenter.model.RoleType;
import ru.university.visacenter.model.User;
import ru.university.visacenter.security.JwtUtils;

import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        log.info("Попытка входа пользователя: {}", loginRequest.getUsername());

        try {
            // Создаем объект аутентификации с именем и паролем
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    );

            // Пытаемся аутентифицировать пользователя
            Authentication authentication = authenticationManager.authenticate(authToken);

            // Сохраняем аутентификацию в контексте безопасности
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // Генерируем JWT токен
            String jwt = jwtUtils.generateJwtToken(authentication);

            // Получаем данные пользователя
            User user = (User) authentication.getPrincipal();

            // Получаем роли пользователя
            var roles = user.getAuthorities().stream()
                    .map(item -> item.getAuthority())
                    .collect(Collectors.toList());

            log.info("Пользователь {} успешно вошел в систему", user.getUsername());

            // Возвращаем токен и данные пользователя
            return ResponseEntity.ok(new LoginResponse(
                    jwt,
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    roles,
                    user.getIsSuperuser()
            ));

        } catch (Exception e) {
            log.error("Ошибка аутентификации: {}", e.getMessage());
            return ResponseEntity
                    .status(401)
                    .body("Неверное имя пользователя или пароль");
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body("Не авторизован");
        }

        User user = (User) authentication.getPrincipal();

        var roles = user.getAuthorities().stream()
                .map(item -> item.getAuthority())
                .collect(Collectors.toList());

        return ResponseEntity.ok(new LoginResponse(
                null,
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                roles,
                user.getIsSuperuser()
        ));
    }
}