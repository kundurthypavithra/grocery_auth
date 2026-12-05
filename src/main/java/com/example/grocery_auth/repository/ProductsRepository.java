package com.example.grocery_auth.repository;

import com.example.grocery_auth.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductsRepository extends JpaRepository<Products, Long> {
}
