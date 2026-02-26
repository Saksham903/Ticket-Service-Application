package com.gursimar.support.auth_service.Service;

import com.gursimar.support.auth_service.Repository.RefreshTokenRepository;
import com.gursimar.support.auth_service.model.Dto.RefreshToken;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public String create(String email) {
        String token = UUID.randomUUID().toString();
        repository.save(new RefreshToken(token, email));
        return token;
    }

    public String validateAndGetEmail(String token) {
        return repository.findById(token)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"))
                .getEmail();
    }

    public void delete(String token) {
        repository.deleteById(token);
    }
}
