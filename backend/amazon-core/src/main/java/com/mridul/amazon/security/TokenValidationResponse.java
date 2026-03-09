package com.mridul.amazon.security;

import lombok.Data;

@Data
public class TokenValidationResponse {

    private boolean valid;
    private String email;
}