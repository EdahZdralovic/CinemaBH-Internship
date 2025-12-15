package com.edahzdralovic.cinemabh.repository.specification;

import com.edahzdralovic.cinemabh.model.Projection;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProjectionSpecifications{

   public static Specification <Projection> filtered(
      List <Long> cityIds,
      List <Long> venueIds,
      List <Long> genreIds,
      LocalDate selectedDate
   ){
      return (root, query, cb) -> {
         List <Predicate> p = new ArrayList <>();
         query.distinct(true);

         Join <?, ?> movie = root.join("movie", JoinType.LEFT);
         Join <?, ?> hall = root.join("cinemaHall", JoinType.LEFT);
         Join <?, ?> venue = hall.join("venue", JoinType.LEFT);
         Join <?, ?> location = venue.join("location", JoinType.LEFT);



         if(selectedDate != null){
            p.add(cb.equal(root.get("dateOfProjection"), selectedDate));
         }
         if(cityIds != null && !cityIds.isEmpty()){
            p.add(location.get("id").in(cityIds));
         }
         if(venueIds != null && !venueIds.isEmpty()){
            p.add(venue.get("id").in(venueIds));
         }
         if(genreIds != null && !genreIds.isEmpty()){
            Join <?, ?> mg = movie.join("movieGenres", JoinType.LEFT);
            p.add(mg.get("genre").get("id").in(genreIds));
         }

         return cb.and(p.toArray(new Predicate[0]));
      };
   }
   public static Specification<Projection> filteredForMovieDetails(
      Long movieId,
      List<Long> cityIds,
      List<Long> venueIds,
      LocalDate selectedDate
   ) {
      return (root, query, cb) -> {
         List<Predicate> p = new ArrayList<>();
         query.distinct(true);

         Join<?, ?> movie = root.join("movie", JoinType.LEFT);
         Join<?, ?> hall = root.join("cinemaHall", JoinType.LEFT);
         Join<?, ?> venue = hall.join("venue", JoinType.LEFT);
         Join<?, ?> location = venue.join("location", JoinType.LEFT);

         p.add(cb.equal(movie.get("id"), movieId));

         if (selectedDate != null) {
            p.add(cb.equal(root.get("dateOfProjection"), selectedDate));
         }

         if (cityIds != null && !cityIds.isEmpty()) {
            p.add(location.get("id").in(cityIds));
         }

         if (venueIds != null && !venueIds.isEmpty()) {
            p.add(venue.get("id").in(venueIds));
         }

         return cb.and(p.toArray(Predicate[]::new));
      };
   }

}
