package com.edahzdralovic.cinemabh.model;

import com.edahzdralovic.cinemabh.model.enums.PgRatingEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table (name = "movies")
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String language;

    @Column (columnDefinition = "TEXT")
    private String synopsis;

    private Integer duration;
    private String coverImageUrl;
    private Date projectionStart;
    private Date projectionEnd;

    @Enumerated (EnumType.STRING)
    private PgRatingEnum pgRating;

    private BigDecimal imbdRating;
    private BigDecimal rottenTomatoesRating;
    private Timestamp archivedAt;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    @OneToMany (mappedBy = "movie", cascade = CascadeType.ALL)
    private List <MovieMedia> media = new ArrayList <>();

    @JsonIgnore
    @OneToMany (mappedBy = "movie", cascade = CascadeType.ALL)
    private List <MovieCrew> crew = new ArrayList <>();

    @OneToMany (mappedBy = "movie", fetch = FetchType.LAZY)
    private List <Projection> projection = new ArrayList <>();

    @OneToMany (mappedBy = "movie", fetch = FetchType.LAZY)
    @org.hibernate.annotations.Fetch (org.hibernate.annotations.FetchMode.SUBSELECT)
    private List <MovieGenre> movieGenres = new ArrayList <>();
}
