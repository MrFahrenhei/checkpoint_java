package com.beraldo.checkpointjava.dto;

import com.beraldo.checkpointjava.persistence.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record UserResponse(
        @NotNull Long id,
        @NotNull String name,
        @NotNull @Email String email
) {
    public UserResponse(User user){
        this(user.getId(), user.getName(), user.getEmail());
    }
}
