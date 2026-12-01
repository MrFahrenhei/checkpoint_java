package com.beraldo.checkpointjava.repository;

import com.beraldo.checkpointjava.persistence.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(@NotNull @Email String email);

    boolean existsByEmailAndIdNot(@NotNull @Email String email, Long userId);
}
