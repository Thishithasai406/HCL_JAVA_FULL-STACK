package com.example.fakestore.service;

import com.example.fakestore.dto.FakeStoreProduct;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class FakeStoreService {
    private final RestClient restClient;

    public FakeStoreService(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://fakestoreapi.com").build();
    }

    public List<FakeStoreProduct> getProducts() {
        return restClient.get()
                .uri("/products")
                .retrieve()
                .body(new ParameterizedTypeReference<List<FakeStoreProduct>>() {});
    }

    public FakeStoreProduct getProductById(Long id) {
        return restClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .body(FakeStoreProduct.class);
    }
}
