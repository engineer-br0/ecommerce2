package com.mridul.amazon.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mridul.amazon.entity.Product;

public interface ProductRepo
        extends JpaRepository<Product, Long> {
}