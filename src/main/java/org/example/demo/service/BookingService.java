package org.example.demo.service;

import com.openai.errors.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.demo.model.Booking;
import org.example.demo.model.BookingRequestDTO;
import org.example.demo.model.Room;
import org.example.demo.repository.BookingRepository;
import org.example.demo.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    public Booking createBooking(BookingRequestDTO bookingRequestDTO){
        if(bookingRequestDTO.getCheckInTime() == null){
            throw new RuntimeException("checkInTime is null");
        }
        if(bookingRequestDTO.getCheckOutTime() == null){
            throw new RuntimeException("checkOutTime is null");
        }
        Room room = roomRepository.findById(bookingRequestDTO.getRoomId()).orElseThrow(()-> new RuntimeException("room not found"));
        if (room.getStatus()== Room.Status.MAINTENANCE){
            throw new RuntimeException("room status is MAINTENANCE");
        }
        if (bookingRepository.existsById(bookingRequestDTO.getRoomId())) {
            throw new RuntimeException("booking already exists");
        }
        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setCheckInTime(bookingRequestDTO.getCheckInTime());
        booking.setCheckOutTime(bookingRequestDTO.getCheckOutTime());
        booking.setCustomerName(booking.getCustomerName());
        String code= UUID.randomUUID().toString();
        booking.setBookingCode(code);
        booking.setStatus("PENDING");
        room.setStatus(Room.Status.BOOKED);
        roomRepository.save(room);
        return bookingRepository.save(booking);
    }
}
