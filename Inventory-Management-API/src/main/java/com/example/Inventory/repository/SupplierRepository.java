package com.example.Inventory.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Inventory.entity.Supplier;

public interface SupplierRepository
        extends JpaRepository<Supplier, Long> {

}
