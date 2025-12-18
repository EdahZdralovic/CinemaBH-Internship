package com.edahzdralovic.cinemabh.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/users")

public class UserController{
   @GetMapping("/email")
   public ResponseEntity <?> me(Authentication auth) {
      if (auth == null || auth instanceof AnonymousAuthenticationToken) {
         return ResponseEntity.status(401).build();
      }
      return ResponseEntity.ok(Map.of(
         "email", auth.getName()
      ));
   }
}
