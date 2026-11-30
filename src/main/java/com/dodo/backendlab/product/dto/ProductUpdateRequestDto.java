package com.dodo.backendlab.product.dto;

public record ProductUpdateRequestDto(
        String productName,
        Long price
) {
}
