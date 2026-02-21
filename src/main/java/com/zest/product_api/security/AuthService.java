package com.zest.product_api.security;

import com.zest.product_api.dto.AuthRequest;
import com.zest.product_api.dto.AuthResponse;
import com.zest.product_api.entity.RefreshToken;
import com.zest.product_api.entity.User;
import com.zest.product_api.repository.UserRepository;
import com.zest.product_api.service.RefreshTokenService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Handles authentication logic.
 */
@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RefreshTokenService refreshTokenService;

    @Autowired
    public AuthService(AuthenticationManager authenticationManager,
                       JwtUtil jwtUtil,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       RefreshTokenService refreshTokenService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.refreshTokenService = refreshTokenService;
    }

    // REGISTER
    public void register(AuthRequest request) {

        User user = new User(
                request.getUsername(),
                passwordEncoder.encode(request.getPassword()),
                "USER"
        );

        userRepository.save(user);
    }

    //  LOGIN
    public AuthResponse login(AuthRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String accessToken = jwtUtil.generateToken(
                user.getUsername(),
                user.getRole()
        );

        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        return new AuthResponse(
                accessToken,
                refreshToken.getToken()
        );
    }

    //  REFRESH TOKEN
    public AuthResponse refreshToken(String requestToken) {

        // Fetch token
        RefreshToken refreshToken = refreshTokenService.findByToken(requestToken);

        // Verify expiry
        refreshTokenService.verifyExpiration(refreshToken);

        User user = refreshToken.getUser();

        //  Delete old refresh token
        refreshTokenService.deleteByUser(user);

        //  Create new refresh token
        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(user);

        // Generate new access token
        String newAccessToken = jwtUtil.generateToken(
                user.getUsername(),
                user.getRole()
        );

        return new AuthResponse(
                newAccessToken,
                newRefreshToken.getToken()
        );
    }

    @Transactional
    public void logout(String refreshToken) {

        RefreshToken token = refreshTokenService.findByToken(refreshToken);

        refreshTokenService.deleteByUser(token.getUser());
    }


}