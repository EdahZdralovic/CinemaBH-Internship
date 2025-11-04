package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface VenueRepository extends JpaRepository<Venue, Long> {

    Page<Venue> findAll(Pageable pageable);
}
