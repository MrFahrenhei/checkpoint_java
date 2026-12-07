package com.beraldo.checkpointjava.repository;

import com.beraldo.checkpointjava.persistence.entity.Room;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    boolean existsByName(@NotBlank String name);

    boolean existsByNameAndIdNot( String name, Long id);

    List<Room> findByStatus(boolean status);

}
