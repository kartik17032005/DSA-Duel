package com.project_dsa_duel.dsa_duel.controllers;

import com.project_dsa_duel.dsa_duel.dto.ForgotPasswordRequestDTO;
import com.project_dsa_duel.dsa_duel.dto.LoginRequestDTO;
import com.project_dsa_duel.dsa_duel.dto.RegisterRequestDTO;
import com.project_dsa_duel.dsa_duel.dto.ResetPasswordRequestDTO;
import com.project_dsa_duel.dsa_duel.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(
            @Valid @RequestBody RegisterRequestDTO requestDTO) {

        String response = authService.register(requestDTO);
        return ResponseEntity.status(201)
                .body(Map.of("message", response)); //for json request
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @Valid @RequestBody LoginRequestDTO requestDTO) {

        String response = authService.login(requestDTO);
        return ResponseEntity.ok(Map.of("message", response));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequestDTO requestDTO) {

        String response = authService.forgotPassword(requestDTO);
        return ResponseEntity.ok(Map.of("message", response));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(
            @Valid @RequestBody ResetPasswordRequestDTO requestDTO) {

        String response = authService.resetPassword(requestDTO);
        return ResponseEntity.ok(Map.of("message", response));
    }
}
