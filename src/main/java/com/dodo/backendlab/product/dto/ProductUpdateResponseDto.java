package com.dodo.backendlab.product.dto;

import com.dodo.backendlab.product.domain.Product;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ProductUpdateResponseDto(
        Long id,
        String name,
        Long price,
        Integer stockQuantity,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

}
