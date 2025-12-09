package com.ni.security.service;

import com.ni.security.model.Token;
import com.ni.security.repository.TokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final TokenRepository tokenRepository;

    public void saveToken(Token token) {
        tokenRepository.save(token);
    }

    public void revokeAllUserTokens(String userId) {
        List<Token> validTokens = tokenRepository.findByUserIdAndExpiredFalseAndRevokedFalse(userId);
        for (Token t : validTokens) {
            t.setExpired(true);
            t.setRevoked(true);
        }
        tokenRepository.saveAll(validTokens);
    }

    // 🔥 Missing method for refresh token lookup
    public Optional<Token> getByRefreshToken(String refreshToken) {
        return tokenRepository.findByRefreshToken(refreshToken);
    }
}