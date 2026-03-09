package com.mridul.amazon.service;

import java.util.List;

import com.mridul.amazon.entity.Product;

public interface ProductService {

    Product addProduct(Product product);

    List<Product> getAllProducts();
    Product getProductById(Long id);
}