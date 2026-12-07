package com.beraldo.checkpointjava.controller;

import com.beraldo.checkpointjava.dto.RoomRequest;
import com.beraldo.checkpointjava.dto.RoomResponse;
import com.beraldo.checkpointjava.enums.RoomStatusFilter;
import com.beraldo.checkpointjava.exception.ConflictException;
import com.beraldo.checkpointjava.exception.NotFoundException;
import com.beraldo.checkpointjava.service.RoomService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
public class RoomController {
    //CRUD methods

    @Autowired
    private RoomService roomService;

    //C create one room
    @PostMapping
    public ResponseEntity<RoomResponse> register(@RequestBody @Valid RoomRequest request){
        RoomResponse room = roomService.registerRoom(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(room);
    }

    //R read (get all by status)
    @GetMapping
    public List<RoomResponse> getAllRooms(@RequestParam(defaultValue = "ACTIVE") RoomStatusFilter status){
        return roomService.getAllRooms(status);
    }

    //R read (get one room by id)
    @GetMapping("/{id}")
    public ResponseEntity<RoomResponse> getOneRoom(@PathVariable("id") @Positive(message = "id must be a positive number") Long roomId){
        RoomResponse room = roomService.getRoom(roomId);
        return ResponseEntity.ok(room);
    }

    //U update on room
    @PutMapping("/{id}")
    public ResponseEntity<String> updateRoom(@PathVariable("id") @Positive(message = "id must be a positive number") Long roomId, @RequestBody @Valid RoomRequest request){
        roomService.updateRoom(roomId, request);
        return ResponseEntity.noContent().build();
    }

    //D delete (sort of)
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<String> removeRoom(@PathVariable("id") Long roomId){
        roomService.deactivateRoom(roomId);
        return ResponseEntity.ok().build();
    }

    // undelete
    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activateRoom(@PathVariable("id") Long roomId) {
        roomService.activateRoom(roomId);
        return ResponseEntity.noContent().build();
    }
}
