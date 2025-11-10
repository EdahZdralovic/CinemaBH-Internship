package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Set;


@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    @EntityGraph(attributePaths = {"movieGenres", "movieGenres.genre"})
    Page<Movie> findByProjectionStartBeforeAndProjectionEndAfter(LocalDate date1, LocalDate date2, Pageable pageable);

    @EntityGraph(attributePaths = {"movieGenres", "movieGenres.genre"})
    Page<Movie> findByProjectionStartAfter(LocalDate date1, Pageable pageable);


}
