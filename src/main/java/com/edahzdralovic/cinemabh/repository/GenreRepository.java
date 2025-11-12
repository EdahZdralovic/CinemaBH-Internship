package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

import java.util.List;

public interface GenreRepository extends JpaRepository<Genre, Long> {

    List<Genre> findAllByOrderByNameAsc();

    String SqlQueryForFiltersUpcoming = """ 
            select distinct g from Genre g
            left join g.movieGenres mg
            join mg.movie m
            join m.projection p 
            join p.cinemaHall c
            join c.venue v  
            join v.location l 
            where (:location_id is null or l.id = :location_id)
            and (:venue_id is null or v.id = :venue_id)
            and (:fromDate is null or :toDate is null or (m.projectionStart <= :toDate and m.projectionEnd >= :fromDate))
            and (:genre_id is null or g.id in :genre_id)
            and (:q is null or lower(m.title) like lower(concat('%', :q, '%')))
            order by g.name asc""";

    @Query(SqlQueryForFiltersUpcoming)
    List<Genre> findFilteredGenres(
            @Param("location_id") Long locationId,
            @Param("venue_id") Long venueId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("genre_id") List<Long> genreIds,
            @Param("q") String q
    );
}