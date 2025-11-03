package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;

@Entity
@Table(name = "movie_genre")
public class MovieGenre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne @JoinColumn(name = "genre_id")
    private Genre genre;

    //napisao rucno geter lakse mi

    public String getGenre() {
        return genre.getName();
    }
}
