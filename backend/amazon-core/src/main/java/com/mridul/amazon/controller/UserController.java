package com.mridul.amazon.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.mridul.amazon.entity.User;
import com.mridul.amazon.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service = service;
    }

    @PostMapping("/internal/create")
    public User create(@RequestBody User user){
    	System.out.println("inside /inernal create...." + user);
        return service.save(user);
    }
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
    	return service.getUser(id);
    }
    
    @GetMapping("/user/id")
    public String getUserId(Authentication authentication) {
    	System.out.println("inside getuser by jwt "+ authentication);
        if (authentication != null && authentication.getPrincipal() instanceof User) {
            User userDetails = (User) authentication.getPrincipal();
            // The getUsername() method typically returns the user ID or email
            return "User ID: " + userDetails;
        }
        return "User not authenticated or user details not found.";
    }
}