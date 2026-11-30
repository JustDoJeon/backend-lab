package com.dodo.backendlab.product.dto;

import com.dodo.backendlab.product.domain.Product;
import lombok.Builder;

import java.time.LocalDateTime;


@Builder
public record ProductResponse(
        Long id,
        String name,
        Long price,
        int stockQuantity,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static ProductResponse from(Product product) {
     ProductResponse productResponse =
             ProductResponse.builder()
                     .id(product.getId())
                     .name(product.getProductName())
                     .price(product.getPrice())
                     .stockQuantity(product.getStockQuantity())
                     .createdAt(product.getCreatedAt())
                     .updatedAt(product.getUpdatedAt())
                     .build();


     return productResponse;   // 기존 builder를 활용하여 구현
    }

}


