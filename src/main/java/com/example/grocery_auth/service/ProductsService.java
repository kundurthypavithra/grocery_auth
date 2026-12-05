package com.example.grocery_auth.service;

import com.example.grocery_auth.entity.Products;
import com.example.grocery_auth.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductsService{

    private final ProductsRepository productsRepo;

    @Autowired
    public ProductsService(ProductsRepository productsRepo) {
        this.productsRepo = productsRepo;
    }

    @Cacheable(value = "products", key = "#id", condition = "#id > 2", unless = "#result.price < 100")
    public Products getProdutDetailsById(long id) {
        System.out.println("getProdutDetailsById fetching from db");
        return productsRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found" + id));
    }

    @Cacheable(value = "productList", key = "'all'")
    public List<Products> getAllProducts(){
        System.out.println("getAllProducts fetching from db");
        return productsRepo.findAll();
    }

    public Products createProducts(Products products) {
        return productsRepo.save(products);
    }

    @Caching(
            put = @CachePut(value = "products", key = "#id"),
            evict = @CacheEvict(value = "productList", allEntries = true)
    )
    public Products updateProducts(Long id,Products products) {
        if(!productsRepo.existsById(id)) {
            throw new RuntimeException("Product not found" + id);
        }
        products.setId(id);
        return productsRepo.save(products);
    }


    @CacheEvict(value = "products", key = "#id")
    public void deleteProducts(Long id) {
        productsRepo.deleteById(id);
    }
}
