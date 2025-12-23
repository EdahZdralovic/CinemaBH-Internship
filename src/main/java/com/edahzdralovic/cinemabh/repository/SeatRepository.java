package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository <Seat, Long>{

   List <Seat> findByHallId(Long hallId);
}

