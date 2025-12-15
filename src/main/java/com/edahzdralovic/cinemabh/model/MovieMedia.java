package com.edahzdralovic.cinemabh.model;

import com.edahzdralovic.cinemabh.model.enums.MediaTypeEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.sql.Timestamp;

@Entity
@Table (name = "movie_media")
@Getter
public class MovieMedia {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "movie_id")
    private Movie movie;

    @Enumerated (EnumType.STRING)
    private MediaTypeEnum mediaType;

    private String mediaUrl;
    private Timestamp createdAt;
}
