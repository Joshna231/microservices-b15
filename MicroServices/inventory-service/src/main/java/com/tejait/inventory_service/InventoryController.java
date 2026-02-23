package com.tejait.inventory_service;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("inventory")
public class InventoryController {

    InventoryRepository repository;

    public InventoryController(InventoryRepository repository) {
        this.repository = repository;
    }

    @PostMapping("add")
    public Inventory saveInventoryDetails(@RequestBody Inventory inventory){
        return repository.save(inventory);
    }

    @GetMapping("getQty/{productId}/{requestQty}")
    public Boolean getProductsQty(@PathVariable Integer productId, @PathVariable Integer requestQty){
        Inventory productInfo=repository.findByProductId(productId);
        return productInfo.getStockQty()>=requestQty;
    }
}
