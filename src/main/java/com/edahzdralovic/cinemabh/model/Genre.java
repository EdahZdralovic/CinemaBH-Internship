package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "genre")
public class Genre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    @OneToMany(mappedBy = "genre")
    private List<MovieGenre> movieGenres;

    public String getName() {
        return this.name;
    }
}
