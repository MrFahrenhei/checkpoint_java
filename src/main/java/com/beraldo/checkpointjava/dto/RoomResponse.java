package com.beraldo.checkpointjava.dto;

import com.beraldo.checkpointjava.persistence.entity.Room;

public record RoomResponse(
        Long id,
        int capacity,
        String name,
        boolean status ) {
    public RoomResponse(Room room){
        this(room.getId(), room.getCapacity(), room.getName(), room.isRoomAvailableToUse());
    }
    public static RoomResponse from(Room room){
        return new RoomResponse(room.getId(), room.getCapacity(), room.getName(), room.isRoomAvailableToUse());
    }
}
