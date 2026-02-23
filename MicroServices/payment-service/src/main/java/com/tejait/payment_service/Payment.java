package com.tejait.payment_service;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name="payment_service")
@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private Long orderId;
    private int amount;
    private String paymentStatus;

}
