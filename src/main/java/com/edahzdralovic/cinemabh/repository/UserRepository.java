package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User, Long>{
   User findByEmail(String username);

   User findById(long id);
}

