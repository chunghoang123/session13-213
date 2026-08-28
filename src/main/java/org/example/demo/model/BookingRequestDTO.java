package org.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDTO {

    private Long roomId;

    private String customerName;

    private LocalDateTime checkInTime;

    private LocalDateTime checkOutTime;
}
