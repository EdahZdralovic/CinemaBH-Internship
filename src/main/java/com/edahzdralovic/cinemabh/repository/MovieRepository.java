package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.model.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    //ovaj entitygraph tek otkrio dobra stvar
    @EntityGraph(attributePaths = {"movieGenres", "movieGenres.genre"})
    Page<Movie> findAll(Pageable pageable);
}

