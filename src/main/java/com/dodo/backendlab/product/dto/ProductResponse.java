package com.dodo.backendlab.product.dto;

public record ProductResponse(
        String name,
        Long price,
        int stockQuantity
) {
}
