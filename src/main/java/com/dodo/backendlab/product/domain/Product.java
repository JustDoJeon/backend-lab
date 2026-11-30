package com.dodo.backendlab.product.domain;

import com.dodo.backendlab.product.common.BaseTimeEntity;
import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductUpdateRequestDto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Objects;

@Table(name = "product")
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private Long price;

    @Column(nullable = false)
    private int stockQuantity;


    public static Product createProduct(String productName, Long price, int stockQuantity) {

        validate(productName, price, stockQuantity);

        Product product = new Product();
        product.productName = productName;
        product.price = price;
        product.stockQuantity = stockQuantity;
        return product;
    }

    private static void validate(
            String productName, Long price, int stockQuantity) {

        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("상품명은 필수입니다.");
        }

        if (price == null || price <= 0) {
            throw new IllegalArgumentException("가격은 0보다 커야 합니다.");
        }

        if (stockQuantity < 0) {
            throw new IllegalArgumentException("재고는 0 이상이어야 합니다.");
        }
    }

    public void updateProduct(String name, Long price) {

        if (name != null) {
            if (name.isBlank()) {
                throw new IllegalArgumentException("상품명은 필수입니다.");
            }
            this.productName = name;
        }

        if (price != null) {
            if (price <= 0) {
                throw new IllegalArgumentException("가격은 0보다 커야 합니다.");
            }
            this.price = price;
        }
    }


}
