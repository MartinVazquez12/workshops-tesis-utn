package com.ps.workshops.services;

import org.springframework.stereotype.Service;

@Service
public interface TokenEmailService {
    void processPasswordReset(String email);
    boolean tokenExists(String token);
    String validateTokenWithReturn(String token);
}
