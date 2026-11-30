package com.beraldo.checkpointjava.repository;

import com.beraldo.checkpointjava.persistence.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
