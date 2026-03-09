package com.mridul.amazon.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.mridul.amazon.entity.Cart;
import com.mridul.amazon.entity.CartItem;
import com.mridul.amazon.entity.Order;
import com.mridul.amazon.entity.OrderItem;
import com.mridul.amazon.entity.Product;
import com.mridul.amazon.repo.CartRepo;
import com.mridul.amazon.repo.OrderRepo;
import com.mridul.amazon.repo.ProductRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepo cartRepo;
    private final OrderRepo orderRepo;
    private final ProductRepo productRepo;

    public Order checkout(Long userId){
    	System.out.println("inside checout");
        Cart cart = cartRepo.findByUserId(userId).orElseThrow();

        Order order = new Order();
        order.setUserId(userId);
        order.setStatus("CREATED");
        double totalAmount = 0;

        for(CartItem item : cart.getItems()){
        	double handlingCharge = 10;
        	Product product = productRepo.getReferenceById(item.getProductId());
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(item.getProductId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(product.getPrice() + handlingCharge);
            orderItem.setOrder(order);
            
            totalAmount += orderItem.getPrice();

            order.getItems().add(orderItem);
        }

        order.setTotalAmount(totalAmount);
        System.out.println("total am "+ totalAmount);

        return orderRepo.save(order);
    }
    
    public Order getOrder(Long orderId){
    	return orderRepo.findById(orderId).get();
    }

}