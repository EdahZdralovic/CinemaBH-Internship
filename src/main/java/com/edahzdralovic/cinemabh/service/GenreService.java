package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.GenreDto;
import com.edahzdralovic.cinemabh.mapper.GenreMapper;
import com.edahzdralovic.cinemabh.repository.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {
    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    public List<GenreDto> getAll() {
        return genreRepository.findAllByOrderByNameAsc()
                .stream().map(genreMapper::toDto).toList();
    }
}