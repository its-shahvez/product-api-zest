package com.zest.product_api.controller;

import com.zest.product_api.dto.AuthRequest;
import com.zest.product_api.dto.AuthResponse;
import com.zest.product_api.dto.RefreshTokenRequest;
import com.zest.product_api.security.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Exposes authentication endpoints.
 */
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        authService.register(request);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody RefreshTokenRequest request) {
        return authService.refreshToken(request.getRefreshToken());
    }

    @PostMapping("/logout")
    public String logout(@RequestBody RefreshTokenRequest request) {
        authService.logout(request.getRefreshToken());
        return "Logged out successfully";
    }

}