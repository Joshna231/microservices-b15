package com.tejait.order_service;

import lombok.AllArgsConstructor;


@AllArgsConstructor
public class PaymentRequest {
    private Long orderId;
    private int amount;
}
