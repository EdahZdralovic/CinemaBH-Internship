package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.List;

@Data
@Entity
@Table(name = "venue")
public class Venue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String street;
    private String phone;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private Timestamp archivedAt;
    private String coverImageUrl;

    @ManyToOne @JoinColumn(name = "location_id")
    private Location location;

    @OneToMany(mappedBy = "venue")
    private List<CinemaHall> halls;
}
