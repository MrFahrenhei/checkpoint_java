package com.beraldo.checkpointjava.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record UserRequest(
        @NotNull
        String name,
        @NotNull
        @Email
        String email
) {
}
