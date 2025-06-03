package com.ps.workshops.controllers;

import com.ps.workshops.services.TokenEmailService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/token")
@CrossOrigin
public class TokenEmailController {

    private final TokenEmailService tokenEmailService;

    public TokenEmailController(TokenEmailService tokenEmailService) {
        this.tokenEmailService = tokenEmailService;
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestParam String email) {
        tokenEmailService.processPasswordReset(email); // Generás token y mandás mail
        return ResponseEntity.ok().build(); // Nunca digas si el mail existe o no
    }

    @GetMapping("/validate-token")
    public ResponseEntity<?> validateToken(@RequestParam String token) {
        boolean exists = tokenEmailService.tokenExists(token);
        if (exists) {
            return ResponseEntity.ok().body("Token válido");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Token inválido o expirado");
        }
    }

    @GetMapping("/validate-token-return")
    public ResponseEntity<?> validateTokenWithReturn(@RequestParam String token) {
        String email = tokenEmailService.validateTokenWithReturn(token);
        if(email == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(email);
    }
}
