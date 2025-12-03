package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.RefreshToken;
import com.edahzdralovic.cinemabh.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByTokenHash(String tokenHash);
    Optional<RefreshToken> findByUser(Users user);
    void deleteByUser(Users user);
}
