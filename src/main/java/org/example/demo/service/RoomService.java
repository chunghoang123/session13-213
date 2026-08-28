package org.example.demo.service;

import lombok.RequiredArgsConstructor;
import org.example.demo.model.Room;
import org.example.demo.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    public List<Room> findAvailableRooms(
            LocalDateTime checkInTime,
            LocalDateTime checkOutTime
    ) {
        return roomRepository.findAvailableRooms(
                checkInTime,
                checkOutTime,
                Room.Status.AVAILABLE
        );
    }
}
