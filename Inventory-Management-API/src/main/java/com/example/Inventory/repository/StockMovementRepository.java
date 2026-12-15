
package com.example.Inventory.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Inventory.entity.StockMovement;

public interface StockMovementRepository
        extends JpaRepository<StockMovement, Long> {

    // Find stock movements for a particular product
    List<StockMovement> findByProduct_IdOrderByMovementDateDesc(Long productId);
}
