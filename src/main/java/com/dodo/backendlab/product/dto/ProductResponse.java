package com.dodo.backendlab.product.dto;

import lombok.Builder;


@Builder
public record ProductResponse(
        Long id,
        String name,
        Long price,
        int stockQuantity
) {
}
