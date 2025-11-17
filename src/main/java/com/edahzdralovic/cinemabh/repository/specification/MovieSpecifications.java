package com.edahzdralovic.cinemabh.repository.specification;

import com.edahzdralovic.cinemabh.model.Movie;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MovieSpecifications {

  public static Specification<Movie> filter(
    Long cityId,
    Long venueId,
    Set<Long> genreIds,
    LocalDate fromDate,
    LocalDate toDate,
    String q
  ) {
    return (root, query, cb) -> {
      query.distinct(true);
      List<Predicate> predicates = new ArrayList<>();

      if (q != null && !q.isBlank()) {
        predicates.add(
          cb.like(cb.lower(root.get("title")), "%" + q.toLowerCase() + "%")
        );
      }
      predicates.add(
        cb.greaterThan(root.get("projectionStart"), LocalDate.now())
      );

      if (fromDate != null && toDate != null) {
        predicates.add(
          cb.greaterThanOrEqualTo(root.get("projectionStart"), fromDate)
        );
        predicates.add(
          cb.lessThanOrEqualTo(root.get("projectionStart"), toDate)
        );
      }

      if (genreIds != null && !genreIds.isEmpty()) {
        Join<?, ?> mg = root.join("movieGenres", JoinType.LEFT);
        predicates.add(mg.get("genre").get("id").in(genreIds));
      }

      if (cityId != null || venueId != null) {
        Join<?, ?> projection = root.join("projection", JoinType.LEFT);
        Join<?, ?> hall = projection.join("cinemaHall", JoinType.LEFT);
        Join<?, ?> venue = hall.join("venue", JoinType.LEFT);

        if (cityId != null) {
          Join<?, ?> location = venue.join("location", JoinType.LEFT);
          predicates.add(cb.equal(location.get("id"), cityId));
        }

        if (venueId != null) {
          predicates.add(cb.equal(venue.get("id"), venueId));
        }
      }
      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}