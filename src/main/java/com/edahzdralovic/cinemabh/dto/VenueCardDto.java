package com.edahzdralovic.cinemabh.dto;


//this dto is used for cards of venues shown on homepage
public record VenueCardDto(
        Long id,
        String title,
        String street,
        LocationDto location,
        String coverImageUrl
) {
}


