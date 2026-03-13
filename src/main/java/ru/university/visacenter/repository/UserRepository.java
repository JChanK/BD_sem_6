package ru.university.visacenter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.university.visacenter.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    boolean existsByUsername(String username);
}
