package com.edahzdralovic.cinemabh.model;

import com.edahzdralovic.cinemabh.model.enums.UserRoleEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

import java.sql.Timestamp;

@Data
@Entity
@Getter
@Table(name = "users")
public class User{
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String email;
   private String street;
   private String imageUrl;
   private String passwordHash;
   private String fullName;
   private String phone;
   private Timestamp createdAt;
   private Timestamp updatedAt;

   @Column(nullable = false)
   private boolean emailVerified = false;

   @ManyToOne
   @JoinColumn(name = "location_id")
   private Location location;

   @Enumerated(EnumType.STRING)
   private UserRoleEnum role;

   @Column(name = "stripe_customer_id")
   private String stripeCustomerId;
}
