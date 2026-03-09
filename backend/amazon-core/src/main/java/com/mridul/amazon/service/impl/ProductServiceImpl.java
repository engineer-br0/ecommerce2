package com.mridul.amazon.service.impl;

import com.mridul.amazon.entity.Product;
import com.mridul.amazon.repo.ProductRepo;
import com.mridul.amazon.service.ProductService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo repo;

    @Override
    public Product addProduct(Product product) {
        return repo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

	@Override
	public Product getProductById(Long id) {
		return repo.getReferenceById(id);
	}
}