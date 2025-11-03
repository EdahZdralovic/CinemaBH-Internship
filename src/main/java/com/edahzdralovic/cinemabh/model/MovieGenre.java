package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table (name = "movie_genres")
public class MovieGenre {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "movie_id")
    private Movie movie;

    @ManyToOne
    @JoinColumn (name = "genre_id")
    private Genre genre;

    //napisao rucno geter lakse mi

    public String getGenre() {
        return genre.getName();
    }
}
