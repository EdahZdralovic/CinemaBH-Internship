package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.dto.MovieFilterParams;
import com.edahzdralovic.cinemabh.mapper.MovieMapper;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.repository.MovieRepository;
import com.edahzdralovic.cinemabh.repository.specification.MovieSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public PageImpl < MovieDto > getMoviesPlayingNow(MovieFilterParams params, Pageable pageable) {
        if ( params.isEmpty() ) {
            Page < Movie > movies = movieRepository.findByProjectionStartBeforeAndProjectionEndAfter( LocalDate.now().plusDays( 1 ), LocalDate.now(), pageable );
            List < MovieDto > dtoList = movies.stream()
                    .map( movie -> movieMapper.toDto( movie, null ) )
                    .toList();

            return new PageImpl <>( dtoList, movies.getPageable(), movies.getTotalElements() );
        } else {
            String search = (params.q() == null || params.q().isBlank()) ? "" : params.q();
            Set < Long > genreIds = params.genreIds();
            LocalDate selectedDate = params.selectedDate();
            List < String > projectionTimes = params.projectionTimes();
            Page < Movie > movies = movieRepository.findAll(
                    MovieSpecifications.currentlyShowingFilter(
                            params.cityId(),
                            params.venueId(),
                            genreIds,
                            search,
                            selectedDate,
                            projectionTimes
                    ),
                    pageable
            );
            List < MovieDto > dtoList = movies.stream()
                    .map( movie -> movieMapper.toDto( movie, selectedDate ) )
                    .toList();

            return new PageImpl <>( dtoList, movies.getPageable(), movies.getTotalElements() );

        }
    }

    public PageImpl < MovieDto > getMoviesComingSoon(MovieFilterParams params, Pageable pageable) {
        if ( params.isEmpty() ) {
            Page < Movie > movies = movieRepository.findByProjectionStartAfter( LocalDate.now(), pageable );
            List < MovieDto > dtoList = movies.stream()
                    .map( movie -> movieMapper.toDto( movie, null ) )
                    .toList();
            return new PageImpl <>( dtoList, movies.getPageable(), movies.getTotalElements() );
        }
        String search = (params.q() == null || params.q().isBlank()) ? "" : params.q();
        LocalDate fromDate = params.fromDate();
        LocalDate toDate = params.toDate();
        Set < Long > genreIds = params.genreIds();
        Page < Movie > movies = movieRepository.findAll(
                MovieSpecifications.upcomingFilter(
                        params.cityId(),
                        params.venueId(),
                        genreIds,
                        fromDate,
                        toDate,
                        search
                ),
                pageable
        );
        List < MovieDto > dtoList = movies.stream()
                .map( movie -> movieMapper.toDto( movie, null ) )
                .toList();

        return new PageImpl <>( dtoList, movies.getPageable(), movies.getTotalElements() );
    }

    //HELPERS FROM HERE TO BOTTOM
    private Set < Long > normalize(List < Long > list) {
        return (list == null || list.isEmpty())
                ? null
                : new HashSet <>( list );
    }

    private MovieFilterParams buildFilterParams(
            List < Long > cityId,
            List < Long > venueId,
            List < Long > genreIds,
            LocalDate fromDate,
            LocalDate toDate,
            String q
    ) {
        return new MovieFilterParams(
                normalize( cityId ),
                normalize( venueId ),
                normalize( genreIds ),
                fromDate,
                toDate,
                q,
                null,
                null
        );
    }

    public Page < MovieDto > getMoviesComingSoonWithFilters(
            List < Long > cityId,
            List < Long > venueId,
            List < Long > genreIds,
            LocalDate fromDate,
            LocalDate toDate,
            String q,
            Pageable pageable
    ) {
        MovieFilterParams params = buildFilterParams(
                cityId,
                venueId,
                genreIds,
                fromDate,
                toDate,
                q
        );
        return getMoviesComingSoon( params, pageable );
    }

}
