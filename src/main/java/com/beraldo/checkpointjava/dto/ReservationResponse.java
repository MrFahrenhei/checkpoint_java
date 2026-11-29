package com.beraldo.checkpointjava.dto;

import com.beraldo.checkpointjava.enums.BookingStatus;
import com.beraldo.checkpointjava.persistence.entity.Reservation;
import com.beraldo.checkpointjava.persistence.entity.Room;
import com.beraldo.checkpointjava.persistence.entity.User;

import java.time.LocalDateTime;

public record ReservationResponse(Long id, LocalDateTime start, LocalDateTime ending, BookingStatus status, User user, Room room) {
    public ReservationResponse(Reservation reservation){
       this(reservation.getId(), reservation.getStart(), reservation.getEnding(), reservation.getStatus(), reservation.getUser(), reservation.getRoom());
    }
}
