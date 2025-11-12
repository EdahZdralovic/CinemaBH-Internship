package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.dto.LocationDto;
import com.edahzdralovic.cinemabh.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Integer> {
    List<Location> findAllByOrderByCityAsc();
}
