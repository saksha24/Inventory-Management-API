package com.example.Inventory.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Inventory.entity.Product;
import com.example.Inventory.entity.StockMovement;
import com.example.Inventory.entity.StockMovementType;
import com.example.Inventory.exception.InsufficientStockException;
import com.example.Inventory.exception.InvalidMovementException;
import com.example.Inventory.exception.ResourceNotFoundException;
import com.example.Inventory.repository.ProductRepository;
import com.example.Inventory.repository.StockMovementRepository;

@Service
public class StockMovementService {

    private final StockMovementRepository stockMovementRepository;
    private final ProductRepository productRepository;

    public StockMovementService(
            StockMovementRepository stockMovementRepository,
            ProductRepository productRepository) {
        this.stockMovementRepository = stockMovementRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public StockMovement saveStockMovement(StockMovement stockMovement) {

        Long productId = stockMovement.getProduct().getId();

        Product product = productRepository.findById(productId)
        		.orElseThrow(() ->
                new ResourceNotFoundException("Product not found with ID: " + productId));

        Integer movementQuantity = stockMovement.getQuantity();

        if (movementQuantity == null || movementQuantity <= 0) {
            throw new InvalidMovementException(
                    "Movement quantity must be greater than zero");
        }

        if (stockMovement.getMovementType() == StockMovementType.STOCK_IN) {

            product.setQuantity(
                    product.getQuantity() + movementQuantity);

        } else if (stockMovement.getMovementType()
                == StockMovementType.STOCK_OUT) {

            if (product.getQuantity() < movementQuantity) {
            	throw new InsufficientStockException("Insufficient stock");
            }

            product.setQuantity(
                    product.getQuantity() - movementQuantity);

        } else {
            throw new RuntimeException("Invalid movement type");
        }

        productRepository.save(product);

        stockMovement.setProduct(product);

        return stockMovementRepository.save(stockMovement);
    }

    public List<StockMovement> getAllStockMovements() {
        return stockMovementRepository.findAll();
    }

    public List<StockMovement> getByProductId(Long productId) {
        return stockMovementRepository
                .findByProduct_IdOrderByMovementDateDesc(productId);
    }
}
