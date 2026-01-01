package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.moviesDto.MovieDto;
import com.edahzdralovic.cinemabh.dto.moviesDto.MovieFilterParams;
import com.edahzdralovic.cinemabh.mapper.MovieMapper;
import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.repository.MovieRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith (MockitoExtension.class)
class MovieServiceTest {
    @Mock
    MovieRepository movieRepository;

    @Mock
    MovieMapper movieMapper;

    @InjectMocks
    MovieService movieService;

    @Test
    void should_get_movies_playing_now_when_params_are_empty() {
        Pageable pageable = PageRequest.of(0, 10);

        MovieFilterParams params = mock(MovieFilterParams.class);
        when(params.isEmpty()).thenReturn(true);

        Movie movie = new Movie();
        MovieDto dto = mock(MovieDto.class);

        Page <Movie> mockPage =
                new PageImpl <>(List.of(movie), pageable, 1);

        when(movieRepository
                .findByProjectionStartBeforeAndProjectionEndAfter(
                        any(LocalDate.class),
                        any(LocalDate.class),
                        eq(pageable)
                ))
                .thenReturn(mockPage);

        when(movieMapper.toDto(movie, null))
                .thenReturn(dto);

        Page <MovieDto> result =
                movieService.getMoviesPlayingNow(params, pageable);

        assertThat(result).isNotNull();
        assertThat(result.getTotalElements()).isEqualTo(1);
        assertThat(result.getContent().get(0)).isSameAs(dto);

        verify(movieRepository, times(1))
                .findByProjectionStartBeforeAndProjectionEndAfter(
                        any(LocalDate.class),
                        any(LocalDate.class),
                        eq(pageable)
                );

        verify(movieMapper, times(1))
                .toDto(movie, null);
    }
}
