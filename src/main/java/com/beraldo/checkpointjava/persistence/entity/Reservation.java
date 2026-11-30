package com.beraldo.checkpointjava.persistence.entity;

import com.beraldo.checkpointjava.enums.BookingStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name="reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // sala fica ocupada a partir dessa data
    private LocalDateTime start;

    // sala fica livre neste instante
    private LocalDateTime ending;

    // não apagar registros ou dados do DB, manter um histórico, por isso é um status para indicar quando ocorreu cancelamentos
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    // uma reserva tem um responsável por ela
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // uma reserve existe em uma sala
    @ManyToOne(fetch = FetchType.LAZY)
    // para não criar reserva com sala em null
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    // protected aqui para o jpa poder usar
    protected Reservation(){}

    public Reservation(Room room, User user, LocalDateTime start, LocalDateTime ending){
        validate(room, start, ending);
        if(user == null){
            throw new IllegalArgumentException("User is required");
        }
        this.user = user;
        this.start = start;
        this.ending = ending;
        this.room = room;
        this.status = BookingStatus.ACTIVE;
    }

    public void cancelReservation(){
        if(status == BookingStatus.CANCELLED){
            throw new IllegalStateException("Reserva já cancelada");
        }
        this.status = BookingStatus.CANCELLED;
    }

    public boolean isActive(){
        return status == BookingStatus.ACTIVE;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnding() {
        return ending;
    }

    public Room getRoom() {
        return room;
    }

    public User getUser() {
        return user;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void reschedule(Room room, LocalDateTime start, LocalDateTime ending) {
        if (!isActive()) {
            throw new IllegalStateException("Cancelled reservation can not be changed");
        }
        validate(room, start, ending);
        this.room = room;
        this.start = start;
        this.ending = ending;
    }

    public boolean conflictWith(Reservation newReservation){
        if(!Objects.equals(this.room.getId(), newReservation.room.getId())) {
            return false;
        }

        if(!this.isActive() || !newReservation.isActive()) {
            return false;
        }
        // primeira reserva começa antes da nova terminar e a nova começa antes de a terminar
        return this.start.isBefore(newReservation.ending) && newReservation.start.isBefore(this.ending);
    }
    private static void validate(Room room, LocalDateTime start, LocalDateTime ending) {
        if (room == null || start == null || ending == null) {
            throw new IllegalArgumentException("Room, start and ending are required");
        }
        if (!room.isRoomAvailableToUse()) {
            throw new IllegalArgumentException("Inactive room can not be reserved");
        }
        if (!ending.isAfter(start)) {
            throw new IllegalArgumentException("Ending must be after start");
        }
    }
}
