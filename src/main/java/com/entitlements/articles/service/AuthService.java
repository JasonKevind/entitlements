package com.entitlements.articles.service;

import com.entitlements.articles.DTO.AuthResponse;
import com.entitlements.articles.DTO.LoginRequest;
import com.entitlements.articles.DTO.SignupRequest;

public interface AuthService {
    public void signup(SignupRequest request);
    public AuthResponse login(LoginRequest request);
}
