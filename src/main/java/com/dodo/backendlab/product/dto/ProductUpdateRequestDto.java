package com.dodo.backendlab.product.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record ProductUpdateRequestDto(

        @Pattern(
                regexp = "(?s).*\\S.*",
                message = "상품명은 공백일 수 없습니다."
        )
        String productName,

        @Positive(message = "가격은 0보다 커야 합니다.")
        Long price

) {
}