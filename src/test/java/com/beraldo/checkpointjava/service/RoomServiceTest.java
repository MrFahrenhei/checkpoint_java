package com.beraldo.checkpointjava.service;

import com.beraldo.checkpointjava.dto.RoomRequest;
import com.beraldo.checkpointjava.dto.RoomResponse;
import com.beraldo.checkpointjava.enums.RoomStatusFilter;
import com.beraldo.checkpointjava.persistence.entity.Room;
import com.beraldo.checkpointjava.repository.RoomRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class RoomServiceTest {
    @InjectMocks
    private RoomService service;
    @Mock
    private RoomRepository repository;
    @Mock
    private Room room;

    @Test
    @DisplayName("Should return all rooms active")
    void shouldReturnAllActiveRooms() {
        //Arrange
        when(repository.findByStatus(true)).thenReturn(List.of(new Room("Room A", 10)));
        //Act
        List<RoomResponse> result = service.getAllRooms(RoomStatusFilter.ACTIVE);
        //Assert
        assertThat(result).extracting(RoomResponse::name).containsExactly("Room A");
        verify(repository).findByStatus(true);
        verify(repository, never()).findAll();
    }

    @Test
    @DisplayName("Should return all rooms inactive")
    void shouldReturnAllInactiveRooms(){
        //Arrange
        Room room = new Room("Room A", 10);
        room.deactivate();
        when(repository.findByStatus(false)).thenReturn(List.of(room));
        //Act
        List<RoomResponse> result = service.getAllRooms(RoomStatusFilter.INACTIVE);
        //Assert
        assertThat(result).extracting(RoomResponse::name).containsExactly("Room A");
        verify(repository).findByStatus(false);
    }
    @Test
    @DisplayName("Should return all rooms")
    void shouldReturnAllRooms(){
        //Arrange
        when(repository.findAll()).thenReturn(List.of(new Room("Room A", 10), new Room("Room B", 5)));
        //Act
        List<RoomResponse> result = service.getAllRooms(RoomStatusFilter.ALL);
        //Assert
        assertThat(result).hasSize(2);
        verify(repository).findAll();
        verify(repository, never()).findByStatus(anyBoolean());
    }

    @Test
    @DisplayName("Should return only one room")
    void shouldReturnOneRoom(){
       //Arrange
        Long roomId = 3L;
        Room room = new Room("Room A", 10);
        given(repository.findById(roomId)).willReturn(Optional.of(room));
       //Act
        RoomResponse result = service.getRoom(roomId);
       //Assert
        assertThat(result.name()).isEqualTo("Room A");
        assertThat(result.capacity()).isEqualTo(10);
        then(repository).should().findById(roomId);
    }

    @Test
    @DisplayName("Should update one room")
    void shouldUpdateRoom(){
        //Arrange
        Long roomId = 3L;
        Room room = new Room("Room A", 10);
        RoomRequest roomRequest = new RoomRequest("Room B", 20);
        given(repository.findById(roomId)).willReturn(Optional.of(room));
        given(repository.existsByNameAndIdNot("Room B", roomId)).willReturn(false);
        //Act
        service.updateRoom(roomId, roomRequest);

        //Assert
        assertThat(room.getName()).isEqualTo("Room B");
        assertThat(room.getCapacity()).isEqualTo(20);

    }
}