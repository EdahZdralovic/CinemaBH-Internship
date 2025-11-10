package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.dto.MovieFilterParams;
import com.edahzdralovic.cinemabh.mapper.MovieMapper;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.MovieGenre;
import com.edahzdralovic.cinemabh.repository.MovieRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public PageImpl<MovieDto> getMoviesPlayingNow(Pageable pageable) {
        //skontao foruu da prikaze film koji se i danas poceo emitovati sto smo imali problem --> LocalDate.now().minusDays(1)
        Page<Movie> movies = movieRepository.findByProjectionStartBeforeAndProjectionEndAfter(LocalDate.now().minusDays(1), LocalDate.now(), pageable);
        List<MovieDto> dtoList = movies.stream()
                .map(movieMapper::toDto)
                .toList();

        return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
    }

    //iskreno ovo je meni vrh i sam skonto majke mi da ne pravim novi service samo cemo ovaj konfigurisati da gleda da li prima parametre ili
    //ne prima i pozvat u controleru dva puta jedno za home page upcoming a drugo za upcoming sajt (koji ce primati parametre)
    public PageImpl<MovieDto> getMoviesComingSoon( MovieFilterParams params, Pageable pageable) {
        if (params.emptyHmm()) { // u controleru ce se koristiti za homepage upcoming
            //skonto foru
            Page<Movie> movies = movieRepository.findByProjectionStartAfter(LocalDate.now(), pageable);

            List<MovieDto> dtoList = movies.stream()
                    .map(movieMapper::toDto)
                    .toList();

            return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
        }
        else {

            String search = (params.q() == null || params.q().isBlank()) ? "" : params.q();
            LocalDate fromDate = params.fromDate() != null ? params.fromDate() : LocalDate.now();
            LocalDate toDate = params.toDate() != null ? params.toDate() : fromDate.plusMonths(48);
            Set<Long> genreIds = (params.genreIds() == null || params.genreIds().isEmpty()) ? null : params.genreIds();
            Page<Movie> movies = movieRepository.searchMovies(params.cityId(), params.venueId(), genreIds, fromDate,
                    toDate, search, pageable);

            List<MovieDto> dtoList = movies.stream()
                    .map(movieMapper::toDto)
                    .toList();

            return new PageImpl<>(dtoList, movies.getPageable(), movies.getTotalElements());
        }

    }

    //mora ovo ne moze null padne sve ako aprametar po parametar ne odradis


}
