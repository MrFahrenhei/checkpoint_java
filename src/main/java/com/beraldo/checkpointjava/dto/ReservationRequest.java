package com.beraldo.checkpointjava.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ReservationRequest(
        @NotNull Long roomId,
        @NotNull Long userId,
        @NotNull LocalDateTime start,
        LocalDateTime ending
) { }
