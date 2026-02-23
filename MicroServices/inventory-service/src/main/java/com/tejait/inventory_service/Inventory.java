package com.tejait.inventory_service;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name="inventory_service")
@Entity
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int productId;
    private int stockQty;
}
