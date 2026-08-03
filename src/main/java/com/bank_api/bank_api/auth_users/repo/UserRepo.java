package com.bank_api.bank_api.auth_users.repo;

import com.bank_api.bank_api.auth_users.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByEmail(@Email @NotBlank(message = "Email is required") String email);
}
