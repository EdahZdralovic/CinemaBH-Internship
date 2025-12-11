package com.edahzdralovic.cinemabh.service;

import com.edahzdralovic.cinemabh.dto.AuthResponse;
import com.edahzdralovic.cinemabh.dto.VerifyDto;
import com.edahzdralovic.cinemabh.exception.badrequest.InvalidCodeException;
import com.edahzdralovic.cinemabh.exception.internal.MailSendFailedException;
import com.edahzdralovic.cinemabh.exception.notfound.CodeNotFoundException;
import com.edahzdralovic.cinemabh.exception.notfound.UserNotFoundException;
import com.edahzdralovic.cinemabh.model.PasswordReset;
import com.edahzdralovic.cinemabh.model.RefreshToken;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.model.enums.VerificationType;
import com.edahzdralovic.cinemabh.repository.PasswordResetRepository;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import com.edahzdralovic.cinemabh.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.sql.Timestamp;

@Service
@Transactional
@RequiredArgsConstructor
public class VerificationService {
  private final PasswordResetRepository repo;
  private final BCryptPasswordEncoder encoder;
  private final EmailService emailService;
  private final JWTService jwtService;
  private final RefreshTokenService refreshTokenService;
  private final UserRepository userRepository;

  private String generateCode(){
    return String.valueOf(new SecureRandom().nextInt(9000) + 1000);
  }

  private Timestamp now(){
    return new Timestamp(System.currentTimeMillis());
  }

  private Timestamp expire(){
    return new Timestamp(System.currentTimeMillis() + 10*60*1000);
  }


   public void generate(User user, VerificationType type) {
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

      try {
         emailService.send(user.getEmail(), code, type);
      } catch (Exception e) {
         e.printStackTrace();
         throw new  MailSendFailedException();
      }

      System.out.println("RESET CODE (" + type + ") → " + code);
   }

   public AuthResponse verify(VerifyDto dto){
      User user = userRepository.findByEmail(dto.email());
      if(user == null)
         throw new UserNotFoundException();

      PasswordReset vr = repo
         .findByUserAndType(user, dto.type())
         .orElseThrow(CodeNotFoundException::new);

      if(!encoder.matches(dto.code(), vr.getCodeHash()))
         throw new InvalidCodeException();

      if(dto.type() == VerificationType.EMAIL_VERIFY){
         user.setEmailVerified(true);
         userRepository.save(user);
         String token = jwtService.generateAccessToken(user.getEmail());
         RefreshToken rt = refreshTokenService.createRefreshToken(user);
         repo.delete(vr);

         return new AuthResponse(token, rt.getTokenHash());
      }

      repo.delete(vr);
      return null;
   }
   public void resendCode(VerifyDto dto){
      User user = userRepository.findByEmail(dto.email());
      if(user == null)
         throw new UserNotFoundException();

      generate(user, dto.type());
   }
}

