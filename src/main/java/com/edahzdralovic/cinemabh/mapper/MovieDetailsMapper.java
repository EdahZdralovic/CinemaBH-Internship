package com.edahzdralovic.cinemabh.mapper;

import com.edahzdralovic.cinemabh.dto.moviesDto.MovieCrewDto;
import com.edahzdralovic.cinemabh.dto.moviesDto.MovieDetailsDto;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.MovieCrew;
import com.edahzdralovic.cinemabh.model.MovieGenre;
import com.edahzdralovic.cinemabh.model.MovieMedia;
import com.edahzdralovic.cinemabh.model.enums.MediaTypeEnum;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieDetailsMapper {

   @Mapping(source = "movieGenres", target = "genres")
   @Mapping(source = "media",       target = "mediaPhotoUrls")
   @Mapping(source = "media",       target = "mediaVideoUrl")
   MovieDetailsDto toDto(Movie movie);

   default List<String> mapGenres(List<MovieGenre> movieGenres) {
      if (movieGenres == null) return List.of();
      return movieGenres.stream()
         .map(mg -> mg.getGenre().getName())
         .toList();
   }

   default List<String> mapMediaPhotoUrls(List<MovieMedia> media) {
      if (media == null) return List.of();
      return media.stream()
         .filter(m -> m.getMediaType() == MediaTypeEnum.PHOTO)
         .map(MovieMedia::getMediaUrl)
         .toList();
   }


   default String mapMediaVideoUrl(List<MovieMedia> media) {
      if (media == null) return null;
      return media.stream()
         .filter(m -> m.getMediaType() == MediaTypeEnum.VIDEO)
         .map(MovieMedia::getMediaUrl)
         .findFirst()
         .orElse(null);
   }


   default List<MovieCrewDto> mapCrew(List<MovieCrew> crew) {
      if (crew == null) return List.of();
      return crew.stream()
         .map(c -> new MovieCrewDto(
            c.getPerson().getFullName(),
            c.getCharacterName(),
            c.getRole()
         ))
         .toList();
   }
}
