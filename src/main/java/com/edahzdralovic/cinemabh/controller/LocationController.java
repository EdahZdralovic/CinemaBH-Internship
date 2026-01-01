package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.venuesDto.LocationDto;
import com.edahzdralovic.cinemabh.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController{
   private final LocationService locationService;

   @GetMapping
   public List <LocationDto> getAllLocations(){
      return locationService.getAll();
   }
}
