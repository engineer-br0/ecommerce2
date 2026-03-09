package com.mridul.authms.service.impl;

import com.mridul.authms.client.AmazonUserClient;
import com.mridul.authms.dto.*;
import com.mridul.authms.entity.Role;
import com.mridul.authms.entity.User;
import com.mridul.authms.repo.RoleRepo;
import com.mridul.authms.repo.UserRepo;
import com.mridul.authms.security.JwtUtil;
import com.mridul.authms.service.AuthService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    
    private final AmazonUserClient amazonClient;

    @Override
    public AuthResponse register(RegisterRequest request) {

        Role role = roleRepo.findByName("ROLE_USER")
                .orElseGet(() -> roleRepo.save(
                        Role.builder().name("ROLE_USER").build()));

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(role))
                .build();

        User savedUser = userRepo.save(user);
        
        UserProfileRequest userProfileRequest = new UserProfileRequest();
        
        userProfileRequest.setUserId(savedUser.getId());
        userProfileRequest.setEmail(savedUser.getEmail());
        userProfileRequest.setName(request.getName());

        amazonClient.createUserProfile(userProfileRequest);

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(user.getId(), token);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
    	System.out.println("login req "+ request);
        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(user.getId(), token);
    }

    @Override
    public TokenValidationResponse validate(String token) {

        boolean valid = jwtUtil.validateToken(token);

        if (!valid)
            return new TokenValidationResponse(false, null);

        String email = jwtUtil.extractEmail(token);

        return new TokenValidationResponse(true, email);
    }
}