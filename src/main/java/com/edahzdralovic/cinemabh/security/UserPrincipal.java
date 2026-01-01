package com.edahzdralovic.cinemabh.security;

import com.edahzdralovic.cinemabh.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

import static com.edahzdralovic.cinemabh.util.StringConstants.COSTUMER;

public class UserPrincipal implements UserDetails{
   private final User user;

   public UserPrincipal(User user){
      this.user = user;
   }

   @Override
   public Collection <? extends GrantedAuthority> getAuthorities(){
      return Collections.singleton(new SimpleGrantedAuthority(COSTUMER));
   }

   @Override
   public String getPassword(){
      return user.getPasswordHash();
   }

   public User getUser() {
      return user;
   }

   @Override
   public String getUsername(){
      return user.getEmail();
   }

   public Long getId(){return user.getId();}

   @Override
   public boolean isAccountNonExpired(){
      return true;
   }

   @Override
   public boolean isEnabled(){return user.isEmailVerified();}

   @Override
   public boolean isAccountNonLocked(){
      return true;
   }

   @Override
   public boolean isCredentialsNonExpired(){
      return true;
   }
}
