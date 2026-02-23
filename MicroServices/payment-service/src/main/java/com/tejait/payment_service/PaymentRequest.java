package com.tejait.payment_service;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PaymentRequest {

    private Long orderId;
    private int amount;
}
