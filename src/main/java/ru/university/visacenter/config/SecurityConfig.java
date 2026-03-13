package ru.university.visacenter.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import ru.university.visacenter.security.AuthTokenFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final AuthTokenFilter authTokenFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        // Публичные эндпоинты
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/swagger-ui/**").permitAll()
                        .requestMatchers("/v3/api-docs/**").permitAll()

                        // ========== ГЛАВНАЯ ТАБЛИЦА ==========
                        // appointments - полный доступ для всех аутентифицированных
                        .requestMatchers(HttpMethod.GET, "/api/appointments/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/appointments/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/appointments/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/appointments/**").authenticated()

                        // ========== ОСНОВНЫЕ ТАБЛИЦЫ ==========
                        // applicants - полный доступ для всех аутентифицированных
                        .requestMatchers(HttpMethod.GET, "/api/applicants/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/applicants/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/applicants/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/applicants/**").authenticated()

                        // ========== СПРАВОЧНЫЕ ТАБЛИЦЫ ==========
                        // employees, visas, applicant_documents, visa_applications - только SUPERUSER на запись
                        .requestMatchers(HttpMethod.GET, "/api/employees/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/employees/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.PUT, "/api/employees/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasAuthority("ROLE_SUPERUSER")

                        .requestMatchers(HttpMethod.GET, "/api/visas/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/visas/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.PUT, "/api/visas/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.DELETE, "/api/visas/**").hasAuthority("ROLE_SUPERUSER")

                        .requestMatchers(HttpMethod.GET, "/api/applicant-documents/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/applicant-documents/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.PUT, "/api/applicant-documents/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.DELETE, "/api/applicant-documents/**").hasAuthority("ROLE_SUPERUSER")

                        .requestMatchers(HttpMethod.GET, "/api/visa-applications/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/visa-applications/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.PUT, "/api/visa-applications/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.DELETE, "/api/visa-applications/**").hasAuthority("ROLE_SUPERUSER")

                        // ========== ВСПОМОГАТЕЛЬНЫЕ ТАБЛИЦЫ ==========
                        // application_documents - только SUPERUSER
                        .requestMatchers(HttpMethod.GET, "/api/application-documents/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.POST, "/api/application-documents/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.PUT, "/api/application-documents/**").hasAuthority("ROLE_SUPERUSER")
                        .requestMatchers(HttpMethod.DELETE, "/api/application-documents/**").hasAuthority("ROLE_SUPERUSER")

                        // ========== ЭКСПОРТ ==========
                        .requestMatchers(HttpMethod.GET, "/api/export/**").hasAuthority("ROLE_SUPERUSER")

                        // ========== БЭКАПЫ ==========
                        .requestMatchers("/api/backup/**").hasAuthority("ROLE_SUPERUSER")

                        .anyRequest().authenticated()
                )

                .addFilterBefore(authTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}