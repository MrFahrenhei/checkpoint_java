package com.beraldo.checkpointjava.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RoomRequest(
        @NotBlank(message = "name is required")
        String name,
        @NotNull(message = "capacity is required")
        @Positive(message = "it must be a positive number")
        Integer capacity
) { }
