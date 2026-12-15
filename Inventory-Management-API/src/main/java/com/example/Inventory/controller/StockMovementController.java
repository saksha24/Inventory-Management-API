
package com.example.Inventory.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.Inventory.entity.StockMovement;
import com.example.Inventory.service.StockMovementService;

@RestController
@RequestMapping("/api/stock-movements")
public class StockMovementController {

    private final StockMovementService stockMovementService;

    public StockMovementController(
            StockMovementService stockMovementService) {
        this.stockMovementService = stockMovementService;
    }

    @PostMapping
    public StockMovement saveStockMovement(
            @RequestBody StockMovement stockMovement) {
        return stockMovementService.saveStockMovement(stockMovement);
    }

    @GetMapping
    public List<StockMovement> getAllStockMovements() {
        return stockMovementService.getAllStockMovements();
    }

    @GetMapping("/product/{productId}")
    public List<StockMovement> getByProductId(
            @PathVariable Long productId) {
        return stockMovementService.getByProductId(productId);
    }
}
