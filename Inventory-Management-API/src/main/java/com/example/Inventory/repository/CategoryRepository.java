package com.example.Inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Inventory.entity.Category;

public interface CategoryRepository
        extends JpaRepository<Category, Long> {

}