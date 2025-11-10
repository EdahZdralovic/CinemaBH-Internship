package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

@Data
@Entity
@Table (name = "projections")
public class Projection {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "cinema_hall_id")
    private CinemaHall cinemaHall;

    @ManyToOne
    @JoinColumn (name = "movie_id")
    private Movie movie;
    private Date dateOfProjection;
    private Time timeOfProjection;
    private Timestamp createdAt;
    private Timestamp updatedAt;

}
