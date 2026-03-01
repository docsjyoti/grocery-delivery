package com.grocery.service;

import com.grocery.model.Product;
import com.grocery.repository.ProductRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    public ProductService(ProductRepository pr) { productRepository = pr; }

    public Page<Product> getProducts(String category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        return category != null && !category.isBlank()
            ? productRepository.findByCategoryAndActiveTrue(category, pageable)
            : productRepository.findByActiveTrue(pageable);
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    public Page<Product> search(String query, int page, int size) {
        return productRepository.search(query, PageRequest.of(page, size));
    }

    public List<String> getCategories() { return productRepository.findAllCategories(); }

    public Product save(Product product) { return productRepository.save(product); }

    public void delete(Long id) {
        Product p = getById(id);
        p.setActive(false);
        productRepository.save(p);
    }
}
