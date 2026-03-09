package com.mridul.amazon.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;

    private int quantity;
    
    private String productName;
    
    private Double productPrice;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    @JsonBackReference
    private Cart cart;
    
    public CartItem(Long productId, int quantity, String name, Double price, Cart cart) {
    	this.productId = productId;
    	this.quantity = quantity;
    	this.productName = name;
    	this.productPrice = price;
    	this.cart = cart;
    }
}