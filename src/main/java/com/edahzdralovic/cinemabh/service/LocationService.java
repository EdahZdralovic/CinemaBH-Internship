package com.edahzdralovic.cinemabh.service;


import com.edahzdralovic.cinemabh.dto.LocationDto;
import com.edahzdralovic.cinemabh.mapper.LocationMapper;
import com.edahzdralovic.cinemabh.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {
    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;

    public List < LocationDto > getAll() {
        return locationRepository.findAllByOrderByCityAsc()
                .stream().map( locationMapper::toDto ).toList();
    }
}
