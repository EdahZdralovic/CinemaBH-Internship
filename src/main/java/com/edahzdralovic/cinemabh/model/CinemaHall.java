package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.List;

@Data
@Entity
@Table(name = "cinema_hall")
public class CinemaHall {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer regularSeats;
    private Integer loveBoxSeats;
    private Integer vipSeats;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private Timestamp archivedAt;

    @ManyToOne @JoinColumn(name = "venue_id")
    private Venue venue;

    @OneToMany(mappedBy = "cinemaHall")
    private List<Seat> seats;

    @OneToMany(mappedBy = "cinemaHall")
    private List<Projection> projections;
}
