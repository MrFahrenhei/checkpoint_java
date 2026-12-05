package com.beraldo.checkpointjava.service;

import com.beraldo.checkpointjava.dto.ReservationRequest;
import com.beraldo.checkpointjava.dto.ReservationResponse;
import com.beraldo.checkpointjava.exception.ConflictException;
import com.beraldo.checkpointjava.exception.NotFoundException;
import com.beraldo.checkpointjava.persistence.entity.Reservation;
import com.beraldo.checkpointjava.persistence.entity.Room;
import com.beraldo.checkpointjava.persistence.entity.User;
import com.beraldo.checkpointjava.repository.ReservationRepository;
import com.beraldo.checkpointjava.repository.RoomRepository;
import com.beraldo.checkpointjava.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository repository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              RoomRepository roomRepository,
                              UserRepository userRepository) {
        this.repository = reservationRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    public List<ReservationResponse> getAllReservations(){
        return repository.findAll().stream().map(ReservationResponse::new).toList();
    }

    public ReservationResponse getReservation(Long id){
        return new ReservationResponse(findReservationOrThrow(id));
    }

    @Transactional
    public void createReservation(ReservationRequest request){
        Room room = findRoomOrThrow(request.roomId());
        User user = findUserOrThrow(request.userId());

        Reservation reservation = new Reservation(room, user, request.start(), request.ending());

        boolean conflict = repository.conflictWith(
                room.getId(), request.start(), request.ending(), null);
        if (conflict) {
            throw new ConflictException("Room already reserved in this period");
        }
        new ReservationResponse(repository.save(reservation));
    }

    @Transactional
    public ReservationResponse updateReservation(Long id, ReservationRequest request){
        Reservation reservation = findReservationOrThrow(id);
        Room room = findRoomOrThrow(request.roomId());

        reservation.reschedule(room, request.start(), request.ending());

        boolean conflict = repository.conflictWith( room.getId(), request.start(), request.ending(), id);
        if (conflict) {
            throw new ConflictException("Room already reserved in this period");
        }

        return new ReservationResponse(reservation);
    }

    @Transactional
    public void cancelReservation(Long id) {
        findReservationOrThrow(id).cancelReservation();
    }

    // método helper para descobrir se existe uma reserva
    private Reservation findReservationOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reservation " + id + " not found"));
    }

    // método helper para descobrir se a sala está disponível
    private Room findRoomOrThrow(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Room " + id + " not found"));
    }

    // método helper para descobrir se o usuário é válido
    private User findUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User " + id + " not found"));
    }
}