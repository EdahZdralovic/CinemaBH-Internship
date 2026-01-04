package com.edahzdralovic.cinemabh.dto.projectionDto;

import java.util.UUID;

public record SeatSessionDto(UUID sessionId, Long projectionId, long expiresAt){
}

