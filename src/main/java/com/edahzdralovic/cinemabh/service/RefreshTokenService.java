package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.exception.unauthorized.SessionExpiredException;
import com.edahzdralovic.cinemabh.model.RefreshToken;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.repository.RefreshTokenRepository;
import com.edahzdralovic.cinemabh.security.JWTService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.Optional;

@Service
public class RefreshTokenService{
   private final RefreshTokenRepository refreshTokenRepository;
   private final JWTService jwtService;

   public RefreshTokenService(RefreshTokenRepository refreshTokenRepository,
                              JWTService jwtService){
      this.refreshTokenRepository = refreshTokenRepository;
      this.jwtService = jwtService;
   }

   @Transactional
   public RefreshToken createRefreshToken(User user){
      refreshTokenRepository.findByUser(user)
         .ifPresent(refreshTokenRepository::delete);

      String tokenString = jwtService.generateRefreshToken(user.getEmail());
      RefreshToken refreshToken = new RefreshToken();
      refreshToken.setUser(user);
      refreshToken.setTokenHash(tokenString);
      refreshToken.setCreatedAt(new Timestamp(System.currentTimeMillis()));
      refreshToken.setExpiresAt(new Timestamp(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000L)); // 7 days

      return refreshTokenRepository.save(refreshToken);
   }

   public Optional <RefreshToken> findByToken(String token){
      return refreshTokenRepository.findByTokenHash(token);
   }

   public RefreshToken verifyExpiration(RefreshToken token){
      if(token.getExpiresAt().before(new Timestamp(System.currentTimeMillis()))){
         refreshTokenRepository.delete(token);
         throw new SessionExpiredException();
      }
      return token;
   }

   @Transactional
   public void deleteByUser(User user){
      refreshTokenRepository.deleteByUser(user);
   }

   @Transactional
   public void delete(RefreshToken token) {
      refreshTokenRepository.delete(token);
   }

}
