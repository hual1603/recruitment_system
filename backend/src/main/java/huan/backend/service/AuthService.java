package huan.backend.service;

import huan.backend.dto.request.LoginRequest;
import huan.backend.dto.request.RefreshTokenRequest;
import huan.backend.dto.request.RegisterRequest;
import huan.backend.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(RefreshTokenRequest request);
}