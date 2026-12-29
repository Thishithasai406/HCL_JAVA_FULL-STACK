
package com.example.fakestore.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FakeStoreProduct(
        Long id,
        String title,
        BigDecimal price,
        String description,
        String category,
        String image,
        Rating rating
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Rating(
            Double rate,
            Integer count
    ) {}
}
