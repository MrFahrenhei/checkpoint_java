package com.beraldo.checkpointjava.service;

import com.beraldo.checkpointjava.dto.ReservationResponse;
import com.beraldo.checkpointjava.persistence.entity.Reservation;
import com.beraldo.checkpointjava.repository.ReservationRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.then;

class ReservationServiceTest {
    @InjectMocks
    private ReservationService service;
    @Mock
    private ReservationRepository repository;
    @Test
    void testShouldListAll(){
        // Act
        service.getAllReservations();
        // Assert
        then(repository).should().findAll();
    }
}