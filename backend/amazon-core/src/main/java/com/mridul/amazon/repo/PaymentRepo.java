package com.mridul.amazon.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mridul.amazon.entity.Payment;

public interface PaymentRepo extends JpaRepository<Payment, Long> {
}