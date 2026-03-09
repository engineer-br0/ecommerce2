package com.mridul.amazon.controller;

import org.springframework.web.bind.annotation.*;

import com.mridul.amazon.dto.CartRequest;
import com.mridul.amazon.entity.Cart;
import com.mridul.amazon.service.CartService;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service){
        this.service = service;
    }

    @PostMapping("/add")
    public Cart addToCart(@RequestBody CartRequest cartRequest){
    	System.out.println("inside addtocart "+ cartRequest);
        return service.addToCart(cartRequest);
    }

    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable Long userId){
        return service.getUserCart(userId);
    }
    
    @PutMapping("/remove/{userId}")
    public void removeCart(@PathVariable Long userId) {
    	service.removeCart(userId);
    }
}