package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <Users, Integer> {
    Users findByEmail(String username);
}

