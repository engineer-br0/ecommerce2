package com.mridul.amazon.service;

import org.springframework.stereotype.Service;

import com.mridul.amazon.entity.User;
import com.mridul.amazon.repo.UserRepo;

@Service
public class UserService {

    private final UserRepo repo;

    public UserService(UserRepo repo){
        this.repo = repo;
    }

    public User save(User user){
        return repo.save(user);
    }
    
    public User getUser(Long id) {
    	return repo.getReferenceById(id);
    }
}
