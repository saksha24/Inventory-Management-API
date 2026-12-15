
package com.example.Inventory.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Inventory.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Find product using SKU
    Optional<Product> findBySku(String sku);

    // Search products by name
    List<Product> findByProductNameContainingIgnoreCase(String productName);

    // Check whether SKU already exists
    boolean existsBySku(String sku);
    
 // Find products by category ID
    List<Product> findByCategory_Id(Long categoryId);

    // Find products by supplier ID
    List<Product> findBySupplier_Id(Long supplierId);
}
