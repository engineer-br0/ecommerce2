package com.mridul.amazon.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.mridul.amazon.entity.Order;
import com.mridul.amazon.service.OrderService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping("/checkout/{userId}")
    public Order checkout(@PathVariable Long userId){
        return service.checkout(userId);
    }
    
    @GetMapping("/{orderId}")
    public Order getOrder(@PathVariable Long orderId){
    	return service.getOrder(orderId);
    }

}