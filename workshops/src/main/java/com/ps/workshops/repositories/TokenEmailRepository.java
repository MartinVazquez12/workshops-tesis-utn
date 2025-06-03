package com.ps.workshops.repositories;

import com.ps.workshops.entities.TokenEmail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface TokenEmailRepository extends JpaRepository<TokenEmail, Long> {
    TokenEmail findByToken(String token);
    void deleteAllByExpirationDateBefore(LocalDateTime dateTime);
}
