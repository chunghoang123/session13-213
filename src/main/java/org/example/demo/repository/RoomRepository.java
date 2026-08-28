package org.example.demo.repository;

import org.example.demo.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    @Query("SELECT r FROM Room r WHERE r.status = 'AVAILABLE' " +
           "AND NOT EXISTS (" +
           "SELECT b FROM Booking b " +
           "WHERE b.room = r " +
           "AND b.checkInTime < :checkOutTime " +
           "AND b.checkOutTime > :checkInTime" +
           ")")
    List<Room> findAvailableRooms(@Param("checkInTime") LocalDateTime checkInTime, @Param("checkOutTime") LocalDateTime checkOutTime, Room.Status available);
}