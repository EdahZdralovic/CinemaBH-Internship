package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.SeatSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;


public interface SeatSessionRepository extends JpaRepository <SeatSession, UUID>{
   Optional <SeatSession> findByUserIdAndProjectionId(Long userId, Long projectionId);
}
