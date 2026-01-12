package com.example.KERUBO.service;

import com.example.KERUBO.model.Product;
import com.example.KERUBO.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) { this.productRepository = productRepository; }


    public List<Product> listAll() { return productRepository.findAll(); }
    public Product save(Product p) { return productRepository.save(p); }
    public Product findById(Long id) { return productRepository.findById(id).orElse(null); }
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

}
