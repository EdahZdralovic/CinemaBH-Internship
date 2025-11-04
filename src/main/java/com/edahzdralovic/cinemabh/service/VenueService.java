package com.edahzdralovic.cinemabh.service;


import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.dto.VenueDto;
import com.edahzdralovic.cinemabh.dto.VenueSmallDto;
import com.edahzdralovic.cinemabh.mapper.VenueMapper;
import com.edahzdralovic.cinemabh.model.Venue;
import com.edahzdralovic.cinemabh.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueService {
    private final VenueRepository venueRepository;
    private final VenueMapper venueMapper;

    public PageImpl<VenueSmallDto> getAllVenues(Pageable pageable) {
        Page<Venue> venues = venueRepository.findAll(pageable);
        List<VenueSmallDto> dtoList = venues.stream()
                .map(venueMapper::toVenueSmallDto)
                .toList();

        return new PageImpl<>(dtoList, venues.getPageable(), venues.getTotalElements());
    }
}
