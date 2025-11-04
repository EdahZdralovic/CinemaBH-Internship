package com.edahzdralovic.cinemabh.controller;


import com.edahzdralovic.cinemabh.dto.VenueDto;
import com.edahzdralovic.cinemabh.dto.VenueSmallDto;
import com.edahzdralovic.cinemabh.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {
    private final VenueService venueService;
    
    @GetMapping("/venues-home") //nazvao sam rutu venues-home jer se renderuju na home stranici al mozda je beze ime
    public PageImpl<VenueSmallDto> getVenues(
            @PageableDefault(page = 0,size = 4)
            Pageable pageable) {
        return venueService.getAllVenues(pageable);
    }
}
