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
import java.util.Set;


@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    @EntityGraph(attributePaths = {"movieGenres", "movieGenres.genre"})
    Page<Movie> findByProjectionStartBeforeAndProjectionEndAfter(LocalDate date1, LocalDate date2, Pageable pageable);

    @EntityGraph(attributePaths = {"movieGenres", "movieGenres.genre"})
    Page<Movie> findByProjectionStartAfter(LocalDate date1, Pageable pageable);


    @EntityGraph(attributePaths = {"movieGenres", "movieGenres.genre", "projections", "projections.cinemaHall",
            "projections.cinemaHall.venue", "projection.cinemaHall.venue.location"})
    @Query(sqlQueryFilterJoinWhere)
    Page<Movie> searchMovies(@Param("cityId") Long cityId, @Param("venueId") Long venueId,
                             @Param("genreIds") Set<Long> genreIds, @Param("fromDate") LocalDate fromDate,
                             @Param("toDate") LocalDate toDate, @Param("q") String q, Pageable pageable);


    String sqlQueryFilterJoinWhere = """ 
            select distinct m from Movie m
            left join m.movieGenres mg  
            left join mg.genre g 
            join m.projections p 
            join p.cinemaHall c
            join c.venue v  
            join v.location l 
            where (:cityId is null or l.id = :cityId)
            and (:venueId is null or v.id = :venueId)
            and (:fromDate is null or :toDate is null or (m.projectionStart <= :toDate and m.projectionEnd >= :fromDate))
            and (:genreIds is null or g.id in :genreIds)
            and (:q is null or lower(m.title) like lower(concat('%', :q, '%')))"""; // sto da ne ovo urednije
//al iskreno sam sam ovo skonto hahaahah

   

