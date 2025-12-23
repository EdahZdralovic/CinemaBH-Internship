package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Entity
@Table(name = "seats")
public class Seat{
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @Column(name = "seat_row", nullable = false)
   private String seatRow;

   @Column(name = "seat_column", nullable = false)
   private Integer seatColumn;
   private Timestamp createdAt;
   private Timestamp updatedAt;

   @ManyToOne
   @JoinColumn(name = "hall_id")
   private CinemaHall hall;


   @ManyToOne
   @JoinColumn(name = "type_id", nullable = false)
   private SeatType seatType;
}
