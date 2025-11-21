package com.edahzdralovic.cinemabh.service;


import com.edahzdralovic.cinemabh.dto.GenreDto;
import com.edahzdralovic.cinemabh.dto.MovieDto;
import com.edahzdralovic.cinemabh.dto.VenueCardDto;
import com.edahzdralovic.cinemabh.dto.VenueDto;

import com.edahzdralovic.cinemabh.mapper.MovieMapper;
import com.edahzdralovic.cinemabh.mapper.VenueMapper;
import com.edahzdralovic.cinemabh.model.Venue;
import com.edahzdralovic.cinemabh.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueService {
  private final VenueRepository venueRepository;
  private final VenueMapper venueMapper;


  public PageImpl<VenueCardDto> getAllVenues(Pageable pageable) {
    Page<Venue> venues = venueRepository.findAll(pageable);
    List<VenueCardDto> dtoList = venues.stream()
      .map(venueMapper::toVenueCardDto)
      .toList();

    return new PageImpl<>(dtoList, venues.getPageable(), venues.getTotalElements());
  }

  public List<VenueDto> getAll(List<Long> cityIds) {
      List<Venue> venues;

      if (cityIds == null || cityIds.isEmpty()) {
          venues = venueRepository.findAllByOrderByNameAsc();
      } else {
          venues = venueRepository.findByLocation_IdIn(cityIds);
      }

      return venues.stream()
              .map(venueMapper::toVenueDto)
              .toList();
  }


}