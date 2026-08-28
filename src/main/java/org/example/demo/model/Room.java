package org.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private int capacity;
    private String description;

    public enum Status {
        AVAILABLE, BOOKED, MAINTENANCE
    }

    @Enumerated(EnumType.STRING)
    private Status status;
}
