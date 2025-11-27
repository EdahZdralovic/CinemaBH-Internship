package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.GenreDto;
import com.edahzdralovic.cinemabh.mapper.GenreMapper;
import com.edahzdralovic.cinemabh.repository.GenreRepository;
import com.edahzdralovic.cinemabh.repository.specification.GenreSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    public List<GenreDto> getGenresByVenuesUpcoming(List<Long> venueIds) {

        var spec = GenreSpecifications.byVenuesUpcoming(venueIds);

        return genreRepository.findAll(spec)
                .stream()
                .map(genreMapper::toDto)
                .toList();
    }

    public List<GenreDto> getAll() {
        return genreRepository.findAll()
                .stream()
                .map(genreMapper::toDto)
                .toList();
    }

    public List<GenreDto> getGenresByDay(
            String selectedDate,
            List<Long> venueIds,
            List<Long> cityIds,
            List<LocalTime> projectionTimes
    ) {

        LocalDate sd = null;
        if (selectedDate != null && !selectedDate.isBlank()) {
            sd = LocalDate.parse(selectedDate);
        }

        var spec = GenreSpecifications.byDay(sd, venueIds, cityIds, projectionTimes);

        return genreRepository.findAll(spec)
                .stream()
                .map(genreMapper::toDto)
                .toList();
    }

}
