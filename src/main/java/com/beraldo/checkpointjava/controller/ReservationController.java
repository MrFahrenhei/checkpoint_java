package com.beraldo.checkpointjava.controller;

import com.beraldo.checkpointjava.dto.ReservationRequest;
import com.beraldo.checkpointjava.dto.ReservationResponse;
import com.beraldo.checkpointjava.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
        try{
            reservationService.createReservation(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Reservation created");
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //R read (all)
    @GetMapping
    public ResponseEntity<List<ReservationResponse>> getAllReservations(){
        List<ReservationResponse> reservationResponse = reservationService.getAllReservations();
        return ResponseEntity.ok(reservationResponse);
    }

    //R read (one)
    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> getOneReservation(@PathVariable Long id){
        ReservationResponse reservation = reservationService.getReservation(id);
        return ResponseEntity.ok(reservation);
    }

    //U update
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateReservation(@PathVariable Long id, @RequestBody @Valid ReservationRequest request){
        //TODO try-catch block with a update method, accepted http status
        return ResponseEntity.noContent().build();
    }

    //D delete (sort of)
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelReservation(@PathVariable Long id){
        //TODO cancel methods
        return ResponseEntity.noContent().build();
    }
}
