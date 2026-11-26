package com.dodo.backendlab.product.dto;

public record ProductCreateResponseDto(
        String name,
        Long price,
        Long stockQuantity
) {
}
