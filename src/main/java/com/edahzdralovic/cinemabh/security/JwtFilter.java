package com.edahzdralovic.cinemabh.security;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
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

import static com.edahzdralovic.cinemabh.util.StringConstants.ACCESS_TOKEN_KEY_WORD;
import static com.edahzdralovic.cinemabh.util.StringConstants.AUTH_URL;

@Component
public class JwtFilter extends OncePerRequestFilter{
   private final JWTService jwtService;
   private final ApplicationContext context;

   public JwtFilter(JWTService jwtService, ApplicationContext context){
      this.jwtService = jwtService;
      this.context = context;
   }

   @Override
   protected void doFilterInternal(HttpServletRequest request,
                                   HttpServletResponse response,
                                   FilterChain filterChain)
      throws ServletException, IOException{

      String path = request.getServletPath();

      if (path.equals("/api/payments/webhook")) {
         filterChain.doFilter(request, response);
         return;
      }

      if(request.getServletPath().startsWith(AUTH_URL)){
         filterChain.doFilter(request, response);
         return;
      }

      String token = extractCookie(request, ACCESS_TOKEN_KEY_WORD);

      if(token != null && SecurityContextHolder.getContext().getAuthentication() == null){
         try{
            String email = jwtService.extractEmail(token);

            UserDetails userDetails =
               context.getBean(MyUserDetailsService.class)
                  .loadUserByUsername(email);

            if(jwtService.validateToken(token, userDetails)){

               UsernamePasswordAuthenticationToken authToken =
                  new UsernamePasswordAuthenticationToken(
                     userDetails,
                     null,
                     userDetails.getAuthorities()
                  );

               authToken.setDetails(
                  new WebAuthenticationDetailsSource().buildDetails(request)
               );

               SecurityContextHolder.getContext().setAuthentication(authToken);
            }

         } catch(JwtException ignored){
         }
      }
      filterChain.doFilter(request, response);
   }

   private String extractCookie(HttpServletRequest request, String name){
      if(request.getCookies() == null) return null;

      for(Cookie cookie : request.getCookies()){
         if(cookie.getName().equals(name)){
            return cookie.getValue();
         }
      }
      return null;
   }
}
