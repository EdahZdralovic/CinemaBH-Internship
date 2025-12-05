package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VenueRepository extends JpaRepository < Venue, Long > {
  Page < Venue > findAll(Pageable pageable);

  List < Venue > findAllByOrderByNameAsc();

  List < Venue > findByLocation_IdIn(List < Long > cityIds);
}

