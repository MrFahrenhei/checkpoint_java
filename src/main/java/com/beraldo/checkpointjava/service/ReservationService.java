package com.beraldo.checkpointjava.service;

import com.beraldo.checkpointjava.dto.ReservationRequest;
import com.beraldo.checkpointjava.dto.ReservationResponse;
import com.beraldo.checkpointjava.persistence.entity.Reservation;
import com.beraldo.checkpointjava.repository.ReservationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository repository; //TODO arrumar para test

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public List<ReservationResponse> getAllReservations(){
        return repository.findAll().stream().map(ReservationResponse::new).toList();
    }

    public ReservationResponse getReservation(Long id){
        return repository.findById(id).stream().findFirst().map(ReservationResponse::new).orElse(null);
    }

    @Transactional
    public Reservation createReservation(Reservation newReservation){
        if(repository.conflictWith(newReservation.getRoom().getId(), newReservation.getStart(), newReservation.getEnding())){
            throw new IllegalStateException("Reservation already taken");
        }
        return repository.save(newReservation);
    }

    @Transactional
    public void updateReservation(Long id, ReservationRequest request){
        // pegar a sala e validar
        // achar o usuário e valida
        // achar a reserva
        // atualizar a reserva e validar
    }


}