package com.mridul.amazon.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mridul.amazon.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
}