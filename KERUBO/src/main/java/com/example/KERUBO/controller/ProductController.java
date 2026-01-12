package com.example.KERUBO.controller;

import com.example.KERUBO.dto.ProductRequest;
import com.example.KERUBO.dto.ProductResponse;
import com.example.KERUBO.model.Product;
import com.example.KERUBO.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Get all products
    @GetMapping
    public List<ProductResponse> getAll() {
        return productService.listAll()
                .stream()
                .map(ProductResponse::fromEntity)
                .toList();
    }

    // Get a single product by ID
    @GetMapping("/{id}")
    public ProductResponse getOne(@PathVariable Long id) {
        return ProductResponse.fromEntity(productService.findById(id));
    }

    // Create product
    @PostMapping
    public ProductResponse create(@RequestBody ProductRequest request) {
        Product p = new Product(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getStock()
        );
        return ProductResponse.fromEntity(productService.save(p));
    }

    // Update product
    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id, @RequestBody ProductRequest request) {
        Product existing = productService.findById(id);
        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setPrice(request.getPrice());
        existing.setStock(request.getStock());

        return ProductResponse.fromEntity(productService.save(existing));
    }

    // Delete product
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }

}
