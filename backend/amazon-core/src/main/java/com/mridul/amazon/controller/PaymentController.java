package com.mridul.amazon.controller;

import org.springframework.web.bind.annotation.*;

import com.mridul.amazon.dto.PaymentRequest;
import com.mridul.amazon.entity.Payment;
import com.mridul.amazon.service.PaymentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public Payment pay(@RequestBody PaymentRequest paymentRequest){

        return service.pay(paymentRequest);
    }
}