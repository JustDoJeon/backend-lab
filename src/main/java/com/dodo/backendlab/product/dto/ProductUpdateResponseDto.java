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
    public static ProductUpdateResponseDto from(Product product) {
        ProductUpdateResponseDto productUpdateResponse =
                ProductUpdateResponseDto.builder()
                        .name(product.getProductName())
                        .price(product.getPrice())
                        .stockQuantity(product.getStockQuantity())
                        .updatedAt(LocalDateTime.now())
                        .build();


        return productUpdateResponse;   // 기존 builder를 활용하여 구현
    }
}
