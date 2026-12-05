package com.example.grocery_auth.controller;

import com.example.grocery_auth.entity.Products;
import com.example.grocery_auth.service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products-maintainance")
public class ProductsController {
    private final ProductsService productsService;

    @Autowired
    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @GetMapping("/products/fetch-product-details")
    public ResponseEntity<Products> getProductsById(@RequestParam Long id) {
        return ResponseEntity.ok(productsService.getProdutDetailsById(id));
    }

    @GetMapping("/products/fetch-all-products")
    public ResponseEntity<List<Products>> getAllProductDetails(){
        return ResponseEntity.ok(productsService.getAllProducts());
    }

    @PostMapping("/products/create-products")
    public ResponseEntity<Products> createProducts(@RequestBody Products products){
        return ResponseEntity.status(HttpStatus.CREATED).body(productsService.createProducts(products));
    }

    @PutMapping("/products/update-products")
    public ResponseEntity<Products> updateProducts(@RequestParam Long id, @RequestBody Products products){
        return ResponseEntity.status(HttpStatus.OK).body(productsService.updateProducts(id, products));
    }

    @DeleteMapping("/products/remove-product")
    public void deleteProducts(@RequestParam Long id){
        productsService.deleteProducts(id);
    }
}
