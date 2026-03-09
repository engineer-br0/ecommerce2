package com.mridul.authms.dto;

import lombok.*;

@Getter
@Setter
public class UserProfileRequest {

    private Long userId;
    private String name;
    private String email;
}