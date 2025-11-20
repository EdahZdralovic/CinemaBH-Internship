package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

import java.util.List;

public interface GenreRepository extends JpaRepository<Genre, Long> {

  List<Genre> findAll();

  @Query (
    """
                    SELECT DISTINCT g
                          FROM Genre g
                          JOIN g.movieGenres mg
                          JOIN mg.movie m
                          JOIN m.projection p
                          JOIN p.cinemaHall h
                          JOIN h.venue v
                          WHERE v.id IN :venueIds
                          AND m.projectionStart > CURRENT_DATE
                          ORDER BY g.name ASC
            """ )
  List<Genre> findUpcomingMoviesByVenues(@Param ( "venueIds" ) List<Long> venueIds);

}