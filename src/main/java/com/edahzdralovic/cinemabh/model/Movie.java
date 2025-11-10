package com.edahzdralovic.cinemabh.model;

import com.edahzdralovic.cinemabh.model.enums.PgRatingEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Entity
@Table(name = "movie")
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String language;
    private String synopsis;
    private Integer duration;
    private String coverImageUrl;
    private Date projectionStart;
    private Date projectionEnd;

    @Enumerated(EnumType.STRING)
    private PgRatingEnum pgRating;

    private BigDecimal imbdRating;
    private BigDecimal rottenTomatosRating;
    private Timestamp archivedAt;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<MovieMedia> media;

    @JsonIgnore
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<MovieCrew> crew;

    @OneToMany(mappedBy = "movie", fetch = FetchType.EAGER)
    private List<MovieGenre> movieGenres = new ArrayList<>();

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<Projection> projections = new ArrayList<>();
}
