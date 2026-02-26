package com.gursimar.support.auth_service.Controller;

import com.gursimar.support.auth_service.Repository.UserRepository;
import com.gursimar.support.auth_service.Security.JwtUtil;
import com.gursimar.support.auth_service.Service.RefreshTokenService;
import com.gursimar.support.auth_service.model.Dto.AuthRequest;
import com.gursimar.support.auth_service.model.Dto.AuthResponse;
import com.gursimar.support.auth_service.Service.AuthService;
import com.gursimar.support.auth_service.model.Dto.LoginRequest;
import com.gursimar.support.auth_service.model.Dto.RefreshRequest;
import com.gursimar.support.auth_service.model.Entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final RefreshTokenService refreshTokenService;
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest request) {
        authService.register(request);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail()).get();
        String accessToken = jwtUtil.generateToken(user);
        String refreshToken = refreshTokenService.create(user.getEmail());

        return new AuthResponse(accessToken, refreshToken);
    }
    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody RefreshRequest request) {

        String email =
                refreshTokenService.validateAndGetEmail(
                        request.getRefreshToken()
                );

        User user = userRepository.findByEmail(email).get();

        String newAccessToken = jwtUtil.generateToken(user);

        return new AuthResponse(newAccessToken, request.getRefreshToken());
    }

    @PostMapping("/logout")
    public void logout(@RequestBody RefreshRequest request) {
        refreshTokenService.delete(request.getRefreshToken());
    }

}
