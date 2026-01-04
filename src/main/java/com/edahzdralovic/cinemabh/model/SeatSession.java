package com.edahzdralovic.cinemabh.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "seat_sessions")
@Getter
@Setter
public class SeatSession {

   @Id
   @GeneratedValue
   private UUID id;

   @Column(nullable = false)
   private Long projectionId;

   @Column(nullable = false)
   private Long userId;

   @Column(nullable = false)
   private Timestamp expiresAt;

   @Column(nullable = false)
   private Timestamp createdAt;
}
