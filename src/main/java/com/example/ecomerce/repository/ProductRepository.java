package com.example.ecomerce.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecomerce.entity.Product;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}