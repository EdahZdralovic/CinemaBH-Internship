package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.AuthResponse;
import com.edahzdralovic.cinemabh.model.PasswordReset;
import com.edahzdralovic.cinemabh.model.RefreshToken;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import com.edahzdralovic.cinemabh.repository.PasswordResetRepository;
import com.edahzdralovic.cinemabh.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.sql.Timestamp;

@Service
@RequiredArgsConstructor
public class VerificationService {
  private final PasswordResetRepository repo;
  private final BCryptPasswordEncoder encoder;
  private final EmailService emailService;
  private final JWTService jwtService;
  private final RefreshTokenService refreshTokenService;
  private String generateCode(){
    return String.valueOf(new SecureRandom().nextInt(9000) + 1000);
  }

  private Timestamp now(){
    return new Timestamp(System.currentTimeMillis());
  }

  private Timestamp expire(){
    return new Timestamp(System.currentTimeMillis() + 10*60*1000);
  }

  public void generate(User user, VerificationType type){
    String code = generateCode();
    String hash = encoder.encode(code);
    repo.deleteByUserAndType(user, type);
    PasswordReset vr = new PasswordReset();
    vr.setUser(user);
    vr.setCodeHash(hash);
    vr.setType(type);
    vr.setCreatedAt(now());
    vr.setExpiresAt(expire());
    repo.save(vr);
    emailService.send(user.getEmail(), code, type);
    System.out.println("RESET CODE (" + type + ") → " + code);
  }

  public AuthResponse verify(User user, String input, VerificationType type){

    PasswordReset vr = repo
        .findByUserAndType(user, type)
        .orElseThrow(() -> new RuntimeException("CODE NOT FOUND"));

    if(!encoder.matches(input, vr.getCodeHash()))
      throw new RuntimeException("INVALID CODE");

    if(type == VerificationType.EMAIL_VERIFY){

      user.setEmailVerified(true);

      String accessToken = jwtService.generateAccessToken(user.getEmail());
      RefreshToken rt = refreshTokenService.createRefreshToken(user);

      long expiresAt = jwtService.extractExpirationUnix(accessToken);

      repo.delete(vr);

      return new AuthResponse(
          accessToken,
          rt.getTokenHash(),
          expiresAt
      );
    }


    repo.delete(vr);
    return null;
  }



}
