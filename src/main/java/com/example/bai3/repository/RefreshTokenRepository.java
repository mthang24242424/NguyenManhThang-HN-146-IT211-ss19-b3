package com.example.bai3.repository;

import com.example.bai3.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);

    List<RefreshToken> findByUserId(Long userId);

    void deleteByUserId(Long userId);

    void deleteByUserIdAndDeviceId(Long userId, String deviceId);

    void deleteByExpiryDateBefore(Instant now);
}
