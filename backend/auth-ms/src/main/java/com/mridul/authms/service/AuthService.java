package com.mridul.authms.service;

import com.mridul.authms.dto.*;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    TokenValidationResponse validate(String token);
}