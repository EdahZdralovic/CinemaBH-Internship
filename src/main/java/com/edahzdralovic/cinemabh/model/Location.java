package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table (name = "locations")
public class Location {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String city;
    private String country;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    @OneToMany (mappedBy = "location", cascade = CascadeType.ALL)
    private List <Venue> venues = new ArrayList <Venue>();

}
