//package ru.university.visacenter.config;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//import ru.university.visacenter.model.RoleType;
//import ru.university.visacenter.model.User;
//import ru.university.visacenter.repository.UserRepository;
//
//import java.util.HashSet;
//import java.util.Set;
//
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class DataInitializer implements CommandLineRunner {
//
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    @Override
//    public void run(String... args) throws Exception {
//        log.info("=== НАЧАЛО ИНИЦИАЛИЗАЦИИ ТЕСТОВЫХ ДАННЫХ ===");
//
//        // Создаем обычного пользователя
//        createUserIfNotExists(
//                "user",
//                "user123",
//                "user@visacenter.ru",
//                Set.of(RoleType.ROLE_USER)
//        );
//
//        // Создаем суперпользователя
//        createUserIfNotExists(
//                "admin",
//                "admin123",
//                "admin@visacenter.ru",
//                Set.of(RoleType.ROLE_USER, RoleType.ROLE_SUPERUSER)
//        );
//
//    }
//
//    private void createUserIfNotExists(String username, String rawPassword,
//                                       String email, Set<RoleType> roles) {
//        if (!userRepository.existsByUsername(username)) {
//            User user = new User();
//            user.setUsername(username);
//            user.setPassword(passwordEncoder.encode(rawPassword)); // Хешируем пароль!
//            user.setEmail(email);
//            user.setRoles(roles); // Сеттер автоматически установит isSuperuser
//
//            userRepository.save(user);
//            log.info("✅ Создан пользователь: {} (роли: {}, суперпользователь: {})",
//                    username, roles, user.getIsSuperuser());
//        } else {
//            log.info("⏭️ Пользователь {} уже существует, пропускаем", username);
//        }
//    }
//}