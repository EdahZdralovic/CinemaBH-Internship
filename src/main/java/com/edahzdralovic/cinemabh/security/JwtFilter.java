package com.edahzdralovic.cinemabh.security;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static com.edahzdralovic.cinemabh.util.StringConstants.AUTHORIZATION;
import static com.edahzdralovic.cinemabh.util.StringConstants.BEARER;

@Component
public class JwtFilter extends OncePerRequestFilter {
   private final JWTService jwtService;
   private final ApplicationContext context;

   public JwtFilter(JWTService jwtService, ApplicationContext context) {
      this.jwtService = jwtService;
      this.context = context;
   }

   @Override
   protected void doFilterInternal(HttpServletRequest request,
                                   HttpServletResponse response,
                                   FilterChain filterChain)
      throws ServletException, IOException {

      if (request.getServletPath().startsWith("/api/auth")) {
         filterChain.doFilter(request, response);
         return;
      }
      String authHeader = request.getHeader(AUTHORIZATION);
      String authToken = null;
      String authUser = null;

      if (authHeader != null && authHeader.startsWith(BEARER)) {
         authToken = authHeader.substring(7);
         try {
            authUser = jwtService.extractEmail(authToken);
         } catch (JwtException e) {
            authUser = null;
         }
      }
      if (authUser != null && SecurityContextHolder.getContext().getAuthentication() == null) {
         UserDetails userDetails =
            context.getBean(MyUserDetailsService.class).loadUserByUsername(authUser);
         if (jwtService.validateToken(authToken, userDetails)) {
            UsernamePasswordAuthenticationToken token =
               new UsernamePasswordAuthenticationToken(
                  userDetails,
                  null,
                  userDetails.getAuthorities()
               );
            token.setDetails(
               new WebAuthenticationDetailsSource().buildDetails(request)
            );
            SecurityContextHolder.getContext().setAuthentication(token);
         }
      }

      filterChain.doFilter(request, response);
   }
}
