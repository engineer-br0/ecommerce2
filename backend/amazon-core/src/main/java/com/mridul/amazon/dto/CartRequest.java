package com.mridul.amazon.dto;

import lombok.Data;

@Data
public class CartRequest {
	private Long userId;
	private Long productId;
    private int quantity;
    private String name;
    private double price;
}
