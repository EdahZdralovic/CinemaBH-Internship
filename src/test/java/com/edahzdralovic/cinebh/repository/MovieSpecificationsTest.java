package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.repository.specification.MovieSpecifications;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class MovieSpecificationTest {

    @Autowired
    MovieRepository movieRepository;


    @Test
    void should_filter_by_title() {
        Movie avatar = new Movie();
        avatar.setTitle("Avatar");
        avatar.setProjectionStart(Date.valueOf(LocalDate.now().plusDays(3)));
        avatar.setProjectionEnd(Date.valueOf(LocalDate.now().plusDays(10)));

        Movie batman = new Movie();
        batman.setTitle("Batman");
        batman.setProjectionStart(Date.valueOf(LocalDate.now().plusDays(3)));
        batman.setProjectionEnd(Date.valueOf(LocalDate.now().plusDays(10)));

        movieRepository.saveAll(List.of(avatar, batman));

        Pageable pageable = PageRequest.of(0, 10);

        Page <Movie> result =
                movieRepository.findAll(
                        MovieSpecifications.upcomingFilter(
                                null,
                                null,
                                null,
                                null,
                                null,
                                "ava" // search
                        ),
                        pageable
                );

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getTitle())
                .isEqualTo("Avatar");
    }
}
