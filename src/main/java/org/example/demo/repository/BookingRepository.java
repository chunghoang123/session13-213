package org.example.demo.repository;

import org.example.demo.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Query("""
    SELECT COUNT(b) > 0
    FROM Booking b
    WHERE b.room.id = :roomId
      AND b.status = 'CONFIRMED'
      AND b.checkInTime < :checkOutTime
      AND b.checkOutTime > :checkInTime
""")
    boolean existsOverlappingBooking(
            @Param("roomId") Long roomId,
            @Param("checkInTime") LocalDateTime checkInTime,
            @Param("checkOutTime") LocalDateTime checkOutTime
    );
}