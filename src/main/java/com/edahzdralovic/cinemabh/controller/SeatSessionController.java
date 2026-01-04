package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.projectionDto.SeatSessionDto;
import com.edahzdralovic.cinemabh.model.SeatSession;
import com.edahzdralovic.cinemabh.security.UserPrincipal;
import com.edahzdralovic.cinemabh.service.SeatSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/seat-sessions")
@RequiredArgsConstructor
public class SeatSessionController {

   private final SeatSessionService service;

   @PostMapping("/start/{projectionId}")
   public SeatSessionDto start(
      @PathVariable Long projectionId,
      @AuthenticationPrincipal UserPrincipal principal
   ) {
      return service.start(projectionId, principal.getId());
   }

   @GetMapping("/{sessionId}")
   public SeatSessionDto get(
      @PathVariable UUID sessionId,
      @AuthenticationPrincipal UserPrincipal principal
   ){
      SeatSession s = service.requireValid(
         sessionId,
         principal.getId(),
         null
      );
      return new SeatSessionDto(
         s.getId(),
         s.getProjectionId(),
         s.getExpiresAt().getTime()
      );
   }

   @PostMapping("/{sessionId}/expire")
   public void expire(
      @PathVariable UUID sessionId,
      @AuthenticationPrincipal UserPrincipal principal
   ){
      service.expire(sessionId, principal.getId());
   }
}
