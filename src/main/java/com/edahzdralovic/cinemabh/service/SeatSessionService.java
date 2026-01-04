package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.projectionDto.SeatSessionDto;
import com.edahzdralovic.cinemabh.exception.conflict.NotThisUserSession;
import com.edahzdralovic.cinemabh.exception.forbidden.DifferentUserPayment;
import com.edahzdralovic.cinemabh.exception.forbidden.ForbiddenException;
import com.edahzdralovic.cinemabh.exception.notfound.BookingNotFound;
import com.edahzdralovic.cinemabh.exception.unauthorized.SessionExpiredException;
import com.edahzdralovic.cinemabh.model.SeatSession;
import com.edahzdralovic.cinemabh.repository.SeatSessionRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SeatSessionService{
   private final SeatSessionRepository repo;

   private static final long FIVE_MIN_MS = 5 * 60 * 1000L;

   @Transactional
   public SeatSessionDto start(Long projectionId, Long userId) {
      Timestamp now = new Timestamp(System.currentTimeMillis());
      Timestamp expires = new Timestamp(now.getTime() + FIVE_MIN_MS);

      SeatSession s = repo.findByUserIdAndProjectionId(userId, projectionId)
         .orElseGet(SeatSession::new);

      s.setUserId(userId);
      s.setProjectionId(projectionId);
      s.setCreatedAt(now);
      s.setExpiresAt(expires);

      repo.saveAndFlush(s);

      return new SeatSessionDto(s.getId(), s.getProjectionId(), s.getExpiresAt().getTime());
   }

   public SeatSession requireValid(UUID sessionId, Long userId, Long projectionId){
      SeatSession s = repo.findById(sessionId)
         .orElseThrow(BookingNotFound::new);

      if(!s.getUserId().equals(userId))
         throw new NotThisUserSession();
      if(!s.getProjectionId().equals(projectionId))
         throw new SessionExpiredException();
      if(s.getExpiresAt().before(new Timestamp(System.currentTimeMillis()))){
         throw new SessionExpiredException();
      }
      return s;
   }

   @Transactional
   public void expire(UUID sessionId, Long userId){
      SeatSession s = repo.findById(sessionId)
         .orElseThrow();

      if(!s.getUserId().equals(userId))
         throw new DifferentUserPayment();

      s.setExpiresAt(new Timestamp(System.currentTimeMillis()));
      repo.save(s);

   }

}