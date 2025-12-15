package com.edahzdralovic.cinemabh.model;

import com.edahzdralovic.cinemabh.model.enums.RoleEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

@Data
@Entity
@Getter
@Table (name = "movie_crews")
public class MovieCrew {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String characterName;

    @ManyToOne
    @JoinColumn (name = "person_id")
    private Person person;

    @ManyToOne
    @JoinColumn (name = "movie_id")
    private Movie movie;

    @Enumerated (EnumType.STRING)
    private RoleEnum role;
}
