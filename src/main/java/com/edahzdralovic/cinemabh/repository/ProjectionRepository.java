package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Projection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ProjectionRepository extends JpaRepository<Projection, Long> {

    @Query("""
        SELECT p
        FROM Projection p
        JOIN p.movie m
        JOIN p.cinemaHall h
        JOIN h.venue v
        JOIN v.location l
        WHERE (:selectedDate IS NULL OR p.dateOfProjection = :selectedDate)
          AND (:genreIds IS NULL OR m.id IN (
                SELECT mg.movie.id
                FROM MovieGenre mg
                WHERE mg.genre.id IN :genreIds
          ))
          AND (:cityIds IS NULL OR l.id IN :cityIds)
          AND (:venueIds IS NULL OR v.id IN :venueIds)
          AND (:q IS NULL OR LOWER(m.title) LIKE LOWER(CONCAT('%', :q, '%')))
        ORDER BY p.timeOfProjection ASC
    """)
    List<Projection> findFilteredProjections(
            @Param("selectedDate") LocalDate selectedDate,
            @Param("genreIds") List<Long> genreIds,
            @Param("cityIds") List<Long> cityIds,
            @Param("venueIds") List<Long> venueIds,
            @Param("q") String q
    );
}
