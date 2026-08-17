package com.franca.authenticationsystemjwt.repository;

import com.franca.authenticationsystemjwt.models.RefreshToken;
import com.franca.authenticationsystemjwt.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    void deleteByUser(User user);
}
