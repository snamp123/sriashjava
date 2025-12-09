package com.ni.security.service;

import com.ni.security.config.JwtService;
import com.ni.security.dto.AuthRequest;
import com.ni.security.dto.AuthResponse;
import com.ni.security.model.Role;
import com.ni.security.model.Token;
import com.ni.security.model.User;
import com.ni.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final TokenService tokenService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public User register(AuthRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        // Default role
        user.setRoles(Set.of(new Role("ROLE_USER")));
        return userRepository.save(user);
    }

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();

        String accessToken = jwtService.generateToken(user.getUsername());
        String refreshToken = jwtService.generateRefreshToken(user.getUsername());

        tokenService.revokeAllUserTokens(user.getId());

        Token token = new Token();
        token.setUserId(user.getId());
        token.setToken(accessToken);
        token.setRefreshToken(refreshToken);
        token.setExpired(false);
        token.setRevoked(false);
        tokenService.saveToken(token);

        return new AuthResponse(accessToken, refreshToken);
    }

    public AuthResponse refresh(String refreshToken) {
        Token storedToken = tokenService.getByRefreshToken(refreshToken)
                .filter(t -> !t.isExpired() && !t.isRevoked())
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        String username = jwtService.extractUsername(refreshToken);
        String newToken = jwtService.generateToken(username);

        Token token = new Token();
        token.setUserId(storedToken.getUserId());
        token.setToken(newToken);
        token.setRefreshToken(refreshToken);
        token.setExpired(false);
        token.setRevoked(false);
        tokenService.saveToken(token);

        return new AuthResponse(newToken, refreshToken);
    }
}
