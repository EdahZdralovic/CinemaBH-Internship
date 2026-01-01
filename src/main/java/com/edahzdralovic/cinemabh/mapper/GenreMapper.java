package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.moviesDto.GenreDto;
import com.edahzdralovic.cinemabh.model.Genre;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GenreMapper{
   GenreDto toDto(Genre g);
}
