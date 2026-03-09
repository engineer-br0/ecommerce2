package com.mridul.amazon.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mridul.amazon.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Long> {
}