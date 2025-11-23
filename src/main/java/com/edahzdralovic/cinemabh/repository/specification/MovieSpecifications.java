package com.edahzdralovic.cinemabh.repository.specification;

import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.Projection;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MovieSpecifications {

    public static Specification<Movie> upcomingFilter(
            Set<Long> cityId,
            Set<Long> venueId,
            Set<Long> genreIds,
            LocalDate fromDate,
            LocalDate toDate,
            String q
    ) {
        return (root, query, cb) -> {
            query.distinct(true);
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(
                    cb.greaterThan(root.get("projectionStart"), LocalDate.now())
            );
            if (q != null && !q.isBlank()) {
                predicates.add(
                        cb.like(cb.lower(root.get("title")), "%" + q.toLowerCase() + "%")
                );
            }
            if (fromDate != null && toDate != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("projectionStart"), toDate));
                predicates.add(cb.greaterThanOrEqualTo(root.get("projectionEnd"), fromDate));
            }
            if (genreIds != null && !genreIds.isEmpty()) {
                Join<?, ?> mg = root.join("movieGenres", JoinType.LEFT);
                predicates.add(mg.get("genre").get("id").in(genreIds));
            }

            if (cityId != null || venueId != null) {
                Join<?, ?> projection = root.join("projection", JoinType.LEFT);
                Join<?, ?> hall = projection.join("cinemaHall", JoinType.LEFT);
                Join<?, ?> venue = hall.join("venue", JoinType.LEFT);

                if (cityId != null && !cityId.isEmpty()) {
                    Join<?, ?> location = venue.join("location", JoinType.LEFT);
                    predicates.add(location.get("id").in(cityId));
                }

                if (venueId != null && !venueId.isEmpty()) {
                    predicates.add(venue.get("id").in(venueId));
                }
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    public static Specification<Movie> currentlyShowingFilter(
            Set<Long> cityId,
            Set<Long> venueId,
            Set<Long> genreIds,
            String q,
            LocalDate selectedDate,
            List<String> projectionTimes
    ) {
        return (root, query, cb) -> {
            query.distinct(true);
            List<Predicate> p = new ArrayList<>();
            if (q != null && !q.isBlank()) {
                p.add(cb.like(cb.lower(root.get("title")), "%" + q.toLowerCase() + "%"));
            }

            Join<Movie, Projection> proj = root.join("projection", JoinType.LEFT);
            if (selectedDate != null) {
                p.add(cb.equal(proj.get("dateOfProjection"), selectedDate));
            }
            if (projectionTimes != null && !projectionTimes.isEmpty()) {
                List<Predicate> timePredicates = new ArrayList<>();
                for (String t : projectionTimes) {
                    try {
                        LocalTime parsed = LocalTime.parse(t.trim());
                        timePredicates.add(cb.equal(proj.get("timeOfProjection"), parsed));
                    } catch (Exception ignored) {
                    }
                }
                if (!timePredicates.isEmpty()) {
                    p.add(cb.or(timePredicates.toArray(new Predicate[0])));
                }
            }

            if (genreIds != null && !genreIds.isEmpty()) {
                Join<?, ?> mg = root.join("movieGenres", JoinType.LEFT);
                p.add(mg.get("genre").get("id").in(genreIds));
            }

            if (cityId != null || venueId != null) {
                Join<?, ?> hall = proj.join("cinemaHall", JoinType.LEFT);
                Join<?, ?> venue = hall.join("venue", JoinType.LEFT);

                if (cityId != null && !cityId.isEmpty()) {
                    Join<?, ?> location = venue.join("location", JoinType.LEFT);
                    p.add(location.get("id").in(cityId));
                }

                if (venueId != null && !venueId.isEmpty()) {
                    p.add(venue.get("id").in(venueId));
                }
            }

            return cb.and(p.toArray(new Predicate[0]));
        };
    }

}