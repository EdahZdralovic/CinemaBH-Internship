package com.edahzdralovic.cinemabh.security;

import com.edahzdralovic.cinemabh.exception.notfound.UserNotFoundException;
import com.edahzdralovic.cinemabh.model.User;
import com.edahzdralovic.cinemabh.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {
   private final UserRepository userRepository;

   @Override
   public UserDetails loadUserByUsername(String email)
      throws UsernameNotFoundException {
      User user = userRepository.findByEmail(email);
      if (user == null) {
         throw new UserNotFoundException();
      }
      return new UserPrincipal(user);
   }
}

