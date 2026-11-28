package com.dodo.backendlab.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductCreateRequestDto(

        @NotBlank @NotNull
        String name,
        @Positive(message = "가격은 0 보다 커야합니다. ") @NotNull
        Long price,
        @PositiveOrZero(message = "재고는 0 이상이어야 합니다.")
        int stockQuantity
) {
}
