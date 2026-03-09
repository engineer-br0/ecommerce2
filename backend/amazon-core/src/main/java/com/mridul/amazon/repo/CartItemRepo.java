package com.mridul.amazon.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mridul.amazon.entity.CartItem;

public interface CartItemRepo extends JpaRepository<CartItem, Long> {
	Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);
	void deleteAllByCartId(Long cartId);
}
