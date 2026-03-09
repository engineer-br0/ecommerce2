package com.mridul.amazon.service;

import org.springframework.stereotype.Service;

import com.mridul.amazon.dto.PaymentRequest;
import com.mridul.amazon.entity.CartItem;
import com.mridul.amazon.entity.Order;
import com.mridul.amazon.entity.Payment;
import com.mridul.amazon.repo.CartItemRepo;
import com.mridul.amazon.repo.CartRepo;
import com.mridul.amazon.repo.OrderRepo;
import com.mridul.amazon.repo.PaymentRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepo repo;
    private final OrderRepo orderRepo;
    private final CartItemRepo cartItemRepo;
    private final CartRepo cartRepo;
    private final CartService cartService;

    public Payment pay(PaymentRequest paymentRequest){

        Payment payment = new Payment();

        payment.setOrderId(paymentRequest.getOrderId());
        payment.setAmount(paymentRequest.getAmount());
        payment.setMethod(paymentRequest.getMethod());
        payment.setStatus("SUCCESS");
        Order order =  orderRepo.getReferenceById(paymentRequest.getOrderId());
        order.setStatus("SUCCESS");
        cartService.removeCart(paymentRequest.getUserId());

        return repo.save(payment);
    }

}