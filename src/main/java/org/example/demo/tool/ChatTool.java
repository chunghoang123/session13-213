package org.example.demo.tool;

import lombok.RequiredArgsConstructor;
import org.example.demo.model.Booking;
import org.example.demo.model.BookingRequestDTO;
import org.example.demo.model.Room;
import org.example.demo.service.BookingService;
import org.example.demo.service.RoomService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ChatTool {
    private final RoomService roomService;
    private final BookingService bookingService;
    @Tool(
            name = "findAvailableRooms",
            description = """
            Tìm các phòng khách sạn còn trống trong khoảng thời gian yêu cầu.
            Sử dụng tool này khi người dùng hỏi phòng còn trống,
            muốn tìm phòng để đặt, hoặc cung cấp thời gian check-in và check-out.
            checkInTime và checkOutTime phải có định dạng yyyy-MM-ddTHH:mm:ss.
            """
    )
    public List<Room> findAvailableRooms(
            String checkInTime,
            String checkOutTime
    ) {

        LocalDateTime checkIn =
                LocalDateTime.parse(checkInTime);

        LocalDateTime checkOut =
                LocalDateTime.parse(checkOutTime);

        return roomService.findAvailableRooms(
                checkIn,
                checkOut
        );
    }
    @Tool(
            name = "bookingRoom",
            description = """
        Đặt phòng khách sạn cho khách hàng.
        Cần có roomId, customerName, checkInTime và checkOutTime.
        Tool sẽ kiểm tra phòng tồn tại, phòng có đang bảo trì không
        và kiểm tra phòng có bị trùng lịch đặt hay không.
        """
    )
    public Booking bookingRoom(
            @ToolParam(description = "ID của phòng cần đặt")
            Long roomId,

            @ToolParam(description = "Tên khách hàng")
            String customerName,

            @ToolParam(description = "Thời gian check-in, định dạng yyyy-MM-ddTHH:mm:ss")
            String checkInTime,

            @ToolParam(description = "Thời gian check-out, định dạng yyyy-MM-ddTHH:mm:ss")
            String checkOutTime
    ) {
        BookingRequestDTO bookingRequestDTO=new BookingRequestDTO();
        bookingRequestDTO.setRoomId(roomId);
        bookingRequestDTO.setCustomerName(customerName);
        bookingRequestDTO.setCheckInTime(LocalDateTime.parse(checkInTime));
        bookingRequestDTO.setCheckOutTime(LocalDateTime.parse(checkOutTime));
        return bookingService.createBooking(bookingRequestDTO);
    }
}
