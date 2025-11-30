package com.edahzdralovic.cinemabh.repository.specification;

import com.edahzdralovic.cinemabh.model.Genre;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class GenreSpecifications {

    public static Specification <Genre> byVenuesUpcoming(List <Long> venueIds) {
        return (root, query, cb) -> {

            query.distinct(true);
            var mg = root.join("movieGenres");
            var movie = mg.join("movie");

            List <Predicate> p = new ArrayList <>();

            p.add(cb.greaterThan(movie.get("projectionStart"), LocalDate.now()));

            if (venueIds != null && !venueIds.isEmpty()) {
                var proj = movie.join("projection");
                var hall = proj.join("cinemaHall");
                var venue = hall.join("venue");

                p.add(venue.get("id").in(venueIds));
            }

            return cb.and(p.toArray(new Predicate[0]));
        };
    }

    public static Specification <Genre> byDay(
            LocalDate selectedDate,
            List <Long> venueIds,
            List <Long> cityIds,
            List <LocalTime> projectionTimes
    ) {
        return (root, query, cb) -> {

            query.distinct(true);

            var mg = root.join("movieGenres", JoinType.LEFT);
            var movie = mg.join("movie", JoinType.LEFT);
            var proj = movie.join("projection", JoinType.INNER);
            Join <?, ?> venue = null;

            List <Predicate> p = new ArrayList <>();

            if (selectedDate != null) {
                p.add(cb.equal(proj.get("dateOfProjection"), selectedDate));
            }
            if ((venueIds != null && !venueIds.isEmpty())
                    || (cityIds != null && !cityIds.isEmpty())) { //this OR operator is here so there is no double join

                var hall = proj.join("cinemaHall", JoinType.LEFT);
                venue = hall.join("venue", JoinType.LEFT);
            }
            if (venueIds != null && !venueIds.isEmpty()) {
                p.add(venue.get("id").in(venueIds));
            }
            if (cityIds != null && !cityIds.isEmpty()) {
                var location = venue.join("location", JoinType.LEFT);
                p.add(location.get("id").in(cityIds));
            }
            if (projectionTimes != null && !projectionTimes.isEmpty()) {
                p.add(proj.get("timeOfProjection").in(projectionTimes));
            }
            return cb.and(p.toArray(new Predicate[0]));
        };
    }

}
