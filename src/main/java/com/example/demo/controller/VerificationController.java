package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.UUID;

import com.example.demo.service.EmailService;

@RestController
@RequestMapping("/api")
public class VerificationController {
    private final EmailService emailService;

    public VerificationController(EmailService emailService) {
        this.emailService = emailService;
    }

   @PostMapping("/users")
    public ResponseEntity<?> verificar(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String token = UUID.randomUUID().toString().substring(0, 8);

        try {
            emailService.enviarCorreo(email, token);
            return ResponseEntity.ok(Map.of("status", "ok", "email", email, "token", token));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("status", "error", "mensaje", e.getMessage()));
        }
    }

}
