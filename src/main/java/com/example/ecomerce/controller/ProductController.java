package com.example.ecomerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecomerce.entity.Product;
import com.example.ecomerce.service.ProductHashService;
import com.example.ecomerce.service.ProductService;
import com.example.ecomerce.service.ProductViewService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductViewService productViewService;
    public final ProductHashService productHashService;

    public ProductController(ProductService productService,ProductViewService productViewService, ProductHashService productHashService) {
        this.productService = productService;
        this.productViewService = productViewService;
        this.productHashService = productHashService;
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProduct(id);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }

    @PostMapping("/{id}/view")
    public Long incrementView(@PathVariable Long id) {
        return productViewService.incrementView(id);
    }

    @GetMapping("/{id}/views")
    public Long getViews(@PathVariable Long id) {
        return productViewService.getViews(id);
    }
}