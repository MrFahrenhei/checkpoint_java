package com.beraldo.checkpointjava.controller;

import com.beraldo.checkpointjava.dto.ReservationRequest;
import com.beraldo.checkpointjava.dto.ReservationResponse;
import com.beraldo.checkpointjava.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {
    //CRUD methods

    @Autowired
    private ReservationService reservationService; //TODO retirar depois para fazer test

    //C create
    @PostMapping
    public ResponseEntity<String> register(@RequestBody @Valid ReservationRequest request){
    //TODO try-catch block with method to register a reservation
    }

    //R read (all)
    @GetMapping
    public ResponseEntity<List<ReservationResponse>> getAllReservations(){
    //TODO list all reservations
    }

    //R read (one)
    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> getOneReservation(@PathVariable Long id){
        //TODO get one reservation
    }

    //U update
    @PutMapping("/{id}")
    public ResponseEntity<ReservationResponse> updateReservation(@PathVariable Long id, @RequestBody @Valid ReservationRequest request){
        //TODO try-catch block with a update method, accepted http status
    }

    //D delete (sort of)
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelReservation(@PathVariable Long id){
        //TODO cancel methods
    }
}
