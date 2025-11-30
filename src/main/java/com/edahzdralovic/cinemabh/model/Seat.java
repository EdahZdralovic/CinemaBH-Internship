package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Entity
@Table (name = "seats")
public class Seat {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String seat_row;
    private Integer seat_column;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    @ManyToOne
    @JoinColumn (name = "hall_id")
    private CinemaHall hall;

    @ManyToOne
    @JoinColumn (name = "type_id")
    private SeatType seatType;
}
