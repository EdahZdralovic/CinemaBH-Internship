package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository <Movie, Long>, JpaSpecificationExecutor <Movie>{
   @EntityGraph(attributePaths = {"movieGenres", "movieGenres.genre"})
   Page <Movie> findByProjectionStartBeforeAndProjectionEndAfter(LocalDate date1, LocalDate date2, Pageable pageable);

   @EntityGraph(attributePaths = {"movieGenres", "movieGenres.genre"})
   Page <Movie> findByProjectionStartAfter(LocalDate date1, Pageable pageable);

   @EntityGraph(attributePaths = {"projection"})
   Page <Movie> findAll(Specification <Movie> spec, Pageable pageable);

   @Query("""
    SELECT m FROM Movie m
    WHERE m.id = :id
""")
   Optional<Movie> findMovieDetails(Long id);

}

