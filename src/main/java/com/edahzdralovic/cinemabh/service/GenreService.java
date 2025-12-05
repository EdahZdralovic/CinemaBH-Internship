package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.GenreDto;
import com.edahzdralovic.cinemabh.mapper.GenreMapper;
import com.edahzdralovic.cinemabh.repository.GenreRepository;
import com.edahzdralovic.cinemabh.repository.specification.GenreSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {
    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    public List < GenreDto > getGenresByVenuesUpcoming(List < Long > venueIds) {
        var spec = GenreSpecifications.byVenuesUpcoming( venueIds );
        return genreRepository.findAll( spec )
                .stream()
                .map( genreMapper::toDto )
                .toList();
    }

    public List < GenreDto > getAll() {
        return genreRepository.findAll()
                .stream()
                .map( genreMapper::toDto )
                .toList();
    }

    public List < GenreDto > getGenresByDay(
            String selectedDate,
            List < Long > venueIds,
            List < Long > cityIds,
            String projectionTimes
    ) {
        LocalDate sd = parseDate( selectedDate );
        List < LocalTime > times = parseTimes( projectionTimes );
        var spec = GenreSpecifications.byDay( sd, venueIds, cityIds, times );

        return genreRepository.findAll( spec )
                .stream()
                .map( genreMapper::toDto )
                .toList();
    }

    //helpers from here to bottom
    private LocalDate parseDate(String value) {
        if ( value == null || value.isBlank() ) return null;
        return LocalDate.parse( value );
    }

    private List < LocalTime > parseTimes(String values) {
        if ( values == null || values.isBlank() ) return null;

        return Arrays.stream( values.split( "," ) )
                .map( String::trim )
                .map( LocalTime::parse )
                .toList();
    }
}
