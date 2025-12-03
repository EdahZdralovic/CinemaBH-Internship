package com.edahzdralovic.cinemabh.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Entity
@Table (name = "refresh_tokens")
public class RefreshToken {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "user_id")
    private Users user;
    private String tokenHash;
    private Timestamp createdAt;
    private Timestamp expiresAt;
}
