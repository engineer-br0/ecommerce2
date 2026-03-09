package com.mridul.authms.client;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mridul.authms.dto.UserProfileRequest;

@Service
public class AmazonUserClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public void createUserProfile(UserProfileRequest request){
    	System.out.println("inside amzn user client...");
        String url = "http://localhost:9101/users/internal/create";

        restTemplate.postForObject(url, request, Void.class);
    }
}