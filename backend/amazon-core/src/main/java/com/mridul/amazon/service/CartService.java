package com.mridul.amazon.service;

import org.springframework.stereotype.Service;

import com.mridul.amazon.dto.CartRequest;
import com.mridul.amazon.entity.Cart;
import com.mridul.amazon.entity.CartItem;
import com.mridul.amazon.repo.CartItemRepo;
import com.mridul.amazon.repo.CartRepo;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    private final CartRepo repo;
    private final CartItemRepo cartItemRepo;

    public CartService(CartRepo repo, CartItemRepo cartItemRepo){
        this.repo = repo;
		this.cartItemRepo = cartItemRepo;
    }

    @Transactional
    public Cart addToCart(CartRequest cartRequest){

        Optional<Cart> cartOptional = repo.findByUserId(cartRequest.getUserId());

        Cart cart;

        if(cartOptional.isPresent()){
            cart = cartOptional.get();
        } else {
            cart = new Cart(cartRequest.getUserId());
            cart = repo.save(cart);
        }

        Optional<CartItem> itemOptional =
                cartItemRepo.findByCartIdAndProductId(cart.getId(), cartRequest.getProductId());

        if(itemOptional.isPresent()){

            CartItem item = itemOptional.get();
            item.setQuantity(item.getQuantity() + cartRequest.getQuantity());
            cartItemRepo.save(item);

        } else {

            CartItem item = new CartItem(
                    cartRequest.getProductId(),
                    cartRequest.getQuantity(),
                    cartRequest.getName(),
                    cartRequest.getPrice(),
                    cart
            );

            cartItemRepo.save(item);
        }

        return cart;
    }

    public Cart getUserCart(Long userId){
    	return repo.findByUserId(userId)
                .orElseGet(() -> {
                    Cart cart = new Cart();
                    cart.setUserId(userId);
                    return repo.save(cart);
                });
    }
    
    @Transactional
    public void removeCart(Long userId) {
    	Cart cart = repo.findByUserId(userId).get();
    	cartItemRepo.deleteAllByCartId(cart.getId());
    }
}