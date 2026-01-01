package com.edahzdralovic.cinemabh.dto.projectionDto;

import java.sql.Date;
import java.sql.Time;

public record ProjectionInfoDto(
   Long id,
   Date dateOfProjection,
   Time timeOfProjection,
   String venueName,
   String venueAddress,
   String hallName
){}


