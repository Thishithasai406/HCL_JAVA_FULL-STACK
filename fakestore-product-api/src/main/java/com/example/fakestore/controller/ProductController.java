package com.example.fakestore.controller;

import com.example.fakestore.dto.FakeStoreProduct;
import com.example.fakestore.dto.ProductRequest;
import com.example.fakestore.entity.Product;
import com.example.fakestore.service.FakeStoreService;
import com.example.fakestore.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;
    private final FakeStoreService fakeStoreService;

    public ProductController(ProductService productService, FakeStoreService fakeStoreService) {
        this.productService = productService;
        this.fakeStoreService = fakeStoreService;
    }

    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody ProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<Product>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException("Page must be >= 0 and size must be between 1 and 100");
        }
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return ResponseEntity.ok(productService.getAll(PageRequest.of(page, size, sort)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id,
                                          @Valid @RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/fakestore")
    public ResponseEntity<List<FakeStoreProduct>> getFakeStoreProducts() {
        return ResponseEntity.ok(fakeStoreService.getProducts());
    }

    @GetMapping("/fakestore/{id}")
    public ResponseEntity<FakeStoreProduct> getFakeStoreProductById(@PathVariable Long id) {
        return ResponseEntity.ok(fakeStoreService.getProductById(id));
    }
}
