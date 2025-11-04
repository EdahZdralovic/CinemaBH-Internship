package com.edahzdralovic.cinemabh.service;


import com.edahzdralovic.cinemabh.dto.VenueSmallDto;
import com.edahzdralovic.cinemabh.mapper.VenueMapper;
import com.edahzdralovic.cinemabh.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VenueService {
    private final VenueRepository venueRepository;
    private final VenueMapper venueMapper;

    public PageImpl<VenueSmallDto> getAllVenues(Pageable pageable) {

    }

}
