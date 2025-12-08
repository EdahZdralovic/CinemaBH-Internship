package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.PasswordReset;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordResetRepository extends JpaRepository < PasswordReset, Integer > {
  Optional < PasswordReset > findByUserAndType(User user, VerificationType type);

  void deleteByUserAndType(User user, VerificationType type);
}

