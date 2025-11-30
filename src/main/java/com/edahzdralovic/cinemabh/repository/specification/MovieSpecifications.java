package com.edahzdralovic.cinemabh.repository.specification;

import com.edahzdralovic.cinemabh.model.Movie;
import com.edahzdralovic.cinemabh.model.Projection;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MovieSpecifications {

    public static Specification <Movie> upcomingFilter(
            Set <Long> cityId,
            Set <Long> venueId,
            Set <Long> genreIds,
            LocalDate fromDate,
            LocalDate toDate,
            String q
    ) {

        return (root, query, cb) -> {
            query.distinct(true);
            List <Predicate> p = new ArrayList <>();
            Join <Movie, ?> proj = root.join("projection", JoinType.LEFT);

            addUpcomingDateGate(p, root, cb);
            addTitleFilter(p, root, cb, q);
            addPeriodFilter(p, root, cb, fromDate, toDate);
            addGenreFilter(p, root, genreIds);
            addLocationFilter(p, proj, cityId, venueId);


            return cb.and(p.toArray(new Predicate[0]));
        };
    }

    public static Specification <Movie> currentlyShowingFilter(
            Set <Long> cityId,
            Set <Long> venueId,
            Set <Long> genreIds,
            String q,
            LocalDate selectedDate,
            List <String> projectionTimes
    ) {

        return (root, query, cb) -> {
            query.distinct(true);

            List <Predicate> p = new ArrayList <>();
            Join <Movie, Projection> proj =
                    root.join("projection", JoinType.LEFT);

            addTitleFilter(p, root, cb, q);
            addDateFilter(p, proj, cb, selectedDate);
            addTimeFilter(p, proj, cb, projectionTimes);
            addGenreFilter(p, root, genreIds);
            addLocationFilter(p, proj, cityId, venueId);

            return cb.and(p.toArray(new Predicate[0]));
        };
    }

    private static void addTitleFilter(
            List <Predicate> p,
            Root <Movie> root,
            CriteriaBuilder cb,
            String q
    ) {
        if (q == null || q.isBlank()) return;

        p.add(cb.like(
                cb.lower(root.get("title")),
                "%" + q.toLowerCase() + "%"
        ));
    }

    private static void addTimeFilter(List <Predicate> p, Join <Movie, Projection> proj, CriteriaBuilder cb, List <String> times) {
        if (times == null || times.isEmpty()) {
            return;
        }
        List <Predicate> tp = new ArrayList <>();
        for (String t : times) {
            try {
                tp.add(cb.equal(proj.get("timeOfProjection"), LocalTime.parse(t.trim())));
            } catch (Exception ignored) {
            }
        }
        if (!tp.isEmpty()) {
            p.add(cb.or(tp.toArray(new Predicate[0])));
        }
    }

    private static void addLocationFilter(List <Predicate> p, Join <Movie, ?> proj, Set <Long> cityId, Set <Long> venueId) {
        if ((cityId == null || cityId.isEmpty()) && (venueId == null || venueId.isEmpty())) {
            return;
        }
        Join <?, ?> hall = proj.join("cinemaHall", JoinType.LEFT);
        Join <?, ?> venue = hall.join("venue", JoinType.LEFT);

        if (venueId != null && !venueId.isEmpty()) {
            p.add(venue.get("id").in(venueId));
        }
        if (cityId != null && !cityId.isEmpty()) {
            Join <?, ?> location = venue.join("location", JoinType.LEFT);
            p.add(location.get("id").in(cityId));
        }
    }

    private static void addGenreFilter(List <Predicate> p, Root <Movie> root, Set <Long> genreIds) {
        if (genreIds == null || genreIds.isEmpty()) return;
        Join <?, ?> mg = root.join("movieGenres", JoinType.LEFT);
        p.add(mg.get("genre").get("id").in(genreIds));
    }

    private static void addDateFilter(List <Predicate> p, Join <Movie, Projection> proj, CriteriaBuilder cb, LocalDate selectedDate) {
        if (selectedDate == null) return;
        p.add(cb.equal(proj.get("dateOfProjection"), selectedDate));
    }

    private static void addUpcomingDateGate(
            List <Predicate> p,
            Root <Movie> root,
            CriteriaBuilder cb
    ) {
        p.add(
                cb.greaterThan(
                        root.get("projectionStart"),
                        LocalDate.now()
                )
        );
    }

    private static void addPeriodFilter(
            List <Predicate> p,
            Root <Movie> root,
            CriteriaBuilder cb,
            LocalDate fromDate,
            LocalDate toDate
    ) {
        if (fromDate == null || toDate == null) return;
        p.add(cb.lessThanOrEqualTo(
                root.get("projectionStart"),
                toDate
        ));
        p.add(cb.greaterThanOrEqualTo(
                root.get("projectionEnd"),
                fromDate
        ));
    }
}
