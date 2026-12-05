package com.beraldo.checkpointjava.service;

import com.beraldo.checkpointjava.repository.RoomRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.then;

class RoomServiceTest {
    @InjectMocks
    private RoomService service;
    @Mock
    private RoomRepository repository;
    @Test
    void shouldReturnAllRooms(){
        service.getAllRooms();
        then(repository).should().findAll();
    }

}