package com.entitlements.articles.service.Impl;

import com.entitlements.articles.DTO.AuthResponse;
import com.entitlements.articles.DTO.SignupRequest;
import com.entitlements.articles.DTO.LoginRequest;
import com.entitlements.articles.exceptions.ForbiddenException;
import com.entitlements.articles.exceptions.UnauthorizedException;
import com.entitlements.articles.entity.UserEntity;
import com.entitlements.articles.repository.UserRepository;
import com.entitlements.articles.security.JwtUtil;
import com.entitlements.articles.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public void signup(SignupRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ForbiddenException("Username already exists");
        }

        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setCountry(request.getCountry());

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {

        UserEntity user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                user
        );

        return new AuthResponse(token);
    }
}

