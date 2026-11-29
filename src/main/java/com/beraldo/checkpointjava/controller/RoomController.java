package com.beraldo.checkpointjava.controller;

import com.beraldo.checkpointjava.dto.RoomRequest;
import com.beraldo.checkpointjava.dto.RoomResponse;
import com.beraldo.checkpointjava.service.RoomService;
import jakarta.validation.Valid;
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
    private RoomService roomService; //TODO remover autowired quando for fazer tests

    //C create
    @PostMapping
    public ResponseEntity<String> register(@RequestBody @Valid RoomRequest request){
        try{
            roomService.registerRoom(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Room created");
        }catch (IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    //R read (all)
    @GetMapping
    public ResponseEntity<List<RoomResponse>> getAllRooms(){
        List<RoomResponse> roomResponses = roomService.getAllRooms();
        return ResponseEntity.ok(roomResponses);
    }

    //R read (one)
    @GetMapping("/{id}")
    public ResponseEntity<RoomResponse> getOneRoom(@PathVariable("id") Long roomId){
        RoomResponse room = roomService.getRoom(roomId);
        return ResponseEntity.ok(room);
    }

    //U update
    @PutMapping("/{id}")
    public ResponseEntity<String> updateRoom(@PathVariable("id") Long roomId, @RequestBody @Valid RoomRequest request){
        try{
            roomService.updateRoom(roomId, request);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Room updated");
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //D delete (sort of)
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<String> removeRoom(@PathVariable("id") Long roomId){
        roomService.deactivateRoom(roomId);
        return ResponseEntity.ok().build();
    }

    // In case the room is free again
    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activateRoom(@PathVariable("id") Long roomId) {
        roomService.activateRoom(roomId);
        return ResponseEntity.noContent().build();
    }
}
