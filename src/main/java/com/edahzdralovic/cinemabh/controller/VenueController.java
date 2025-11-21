package com.edahzdralovic.cinemabh.controller;


import com.edahzdralovic.cinemabh.dto.GenreDto;
import com.edahzdralovic.cinemabh.dto.VenueDto;
import com.edahzdralovic.cinemabh.dto.VenueCardDto;
import com.edahzdralovic.cinemabh.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {
    private final VenueService venueService;
    
    @GetMapping("/pageable")
    public PageImpl<VenueCardDto> getVenues(
            @PageableDefault(page = 0,size = 4) Pageable pageable) {
        return venueService.getAllVenues(pageable);
    }
    @GetMapping("/all")
    public List<VenueDto> getVenues(
            @RequestParam(required = false) List<Long> cityId
    ) {
        return venueService.getAll(cityId);
    }

}
