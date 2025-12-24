package com.edahzdralovic.cinemabh.model;

import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Entity
@Table ( name = "password_resets" )
public class PasswordReset {

  @Id
  @GeneratedValue ( strategy = GenerationType.IDENTITY )
  private Long id;

  @ManyToOne
  @JoinColumn ( name = "user_id" )
  private User user;
  private String codeHash;

  @Enumerated ( EnumType.STRING )
  private VerificationType type;

  private Timestamp expiresAt;
  private Timestamp createdAt;
}