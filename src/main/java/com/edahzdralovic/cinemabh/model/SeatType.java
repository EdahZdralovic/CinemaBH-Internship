package com.edahzdralovic.cinemabh.model;

import com.edahzdralovic.cinemabh.model.enums.SeatTypeEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Entity
@Table (name = "seat_types")
public class SeatType {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated (EnumType.STRING)
    private SeatTypeEnum type;
    //this shoud be type not seat_type it can make problems with database because there is table seat_types

    private Double price;
    private Timestamp createdAt;
    private Timestamp updatedAt;
}
