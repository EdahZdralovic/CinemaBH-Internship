package com.edahzdralovic.cinemabh.model;

import com.edahzdralovic.cinemabh.model.enums.BookingStatusEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

import java.sql.Timestamp;
import java.util.List;

@Data
@Entity
@Table(name = "bookings")
@Getter
public class Booking{
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @ManyToOne
   @JoinColumn(name = "user_id")
   private User user;

   @Enumerated(EnumType.STRING)
   private BookingStatusEnum status;

   private Double price;
   private Timestamp reservedAt;
   private Timestamp reservedUntil;
   private Timestamp paymentUntil;
   private Timestamp paidAt;
   private Timestamp createdAt;
   private Timestamp updatedAt;

   @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true)
   private List <Ticket> tickets;

   @ManyToOne(fetch = FetchType.LAZY)
   @JoinColumn(name = "seat_session_id")
   private SeatSession seatSession;

}
