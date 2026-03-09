package com.mridul.amazon.dto;

import org.springframework.web.bind.annotation.RequestParam;

import lombok.Data;

@Data
public class PaymentRequest {
	Long orderId;
    Double amount;
    String method;
    Long userId;
}
