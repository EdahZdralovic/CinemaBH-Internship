package com.edahzdralovic.cinemabh.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import static com.edahzdralovic.cinemabh.util.StringConstants.*;

@RestController
@RequestMapping("/api/users")
public class UserController{

   @GetMapping("/email")
   public ResponseEntity<?> emailRole(Authentication auth) {
      if (auth == null || auth instanceof AnonymousAuthenticationToken) {
         return ResponseEntity.status(401).build();
      }
      return ResponseEntity.ok(Map.of(
         EMAIL_KEY_WORD, auth.getName(),
         ROLE_KEY_WORD, auth.getAuthorities()
            .stream()
            .map(GrantedAuthority::getAuthority)
            .findFirst()
            .orElse(CUSTOMER)
      ));
   }
}
