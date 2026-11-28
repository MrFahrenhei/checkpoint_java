package com.beraldo.checkpointjava.service;

import com.beraldo.checkpointjava.dto.RoomRequest;
import com.beraldo.checkpointjava.dto.RoomResponse;
import com.beraldo.checkpointjava.exception.NotFoundException;
import com.beraldo.checkpointjava.persistence.entity.Room;
import com.beraldo.checkpointjava.repository.RoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepository;

    public List<RoomResponse> getAllRooms(){
        return roomRepository.findAll().stream().map(RoomResponse::new).toList();
    }

    public RoomResponse getRoom(Long id){
        return roomRepository.findById(id).stream().findFirst().map(RoomResponse::new).orElse(null);
    }

    public RoomResponse registerRoom(RoomRequest room){
        boolean alreadyExits = roomRepository.existsByName(room.name());
        if(alreadyExits){
            throw new IllegalArgumentException("already exists a room with this name");
        }
        Room saved = roomRepository.save(new Room(room.name(), room.capacity()));
        return new RoomResponse(saved);
    }

    @Transactional
    public RoomResponse updateRoom(Long id, RoomRequest request) {
        Room room = roomRepository.findById(id).orElseThrow(()->new NotFoundException("Room id "+id+" not found "));

        // procura se o nome não está repetido (e evita procurar ela mesma)
        if (roomRepository.existsByNameAndIdNot(request.name(), id)) {
            throw new IllegalArgumentException("already exists a room with this name");
        }

        room.update(request.name(), request.capacity());
        return new RoomResponse(room);  // o @Transactional salva sozinho porque ele observa mudanças nos objetos JPA
    }

    @Transactional
    public void deactivateRoom(Long id) {
        Room room = roomRepository.findById(id).orElseThrow(()->new NotFoundException("Room id "+id+" not found "));
        room.deactivate();
    }

    @Transactional
    public void activateRoom(Long id) {
        Room room = roomRepository.findById(id).orElseThrow(()->new NotFoundException("Room id "+id+" not found "));
        room.activate();
    }

}
