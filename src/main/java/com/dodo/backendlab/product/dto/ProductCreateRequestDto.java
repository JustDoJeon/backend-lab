package com.dodo.backendlab.product.dto;

public record ProductCreateRequestDto(
        String name,
        Long price,
        Long stockQuantity
) {
}
