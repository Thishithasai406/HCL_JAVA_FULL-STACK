package com.example.fakestore.service;

import com.example.fakestore.dto.ProductRequest;
import com.example.fakestore.entity.Product;
import com.example.fakestore.exception.ProductNotFoundException;
import com.example.fakestore.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(ProductRequest request) {
        Product product = new Product();
        copyRequest(request, product);
        return repository.save(product);
    }

    public Page<Product> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Product getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product update(Long id, ProductRequest request) {
        Product product = getById(id);
        copyRequest(request, product);
        return repository.save(product);
    }

    public void delete(Long id) {
        Product product = getById(id);
        repository.delete(product);
    }

    private void copyRequest(ProductRequest request, Product product) {
        product.setTitle(request.getTitle());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());
        product.setImage(request.getImage());
    }
}
