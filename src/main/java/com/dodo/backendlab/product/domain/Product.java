package com.dodo.backendlab.product.domain;

import com.dodo.backendlab.product.common.BaseTimeEntity;
import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Table(name = "product")
@Entity
public class Product extends BaseTimeEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    private Long price;

    private int stockQuantity;


    public static Product createProduct(String productName,Long price, int stockQuantity){
        Product product = new Product();
        product.productName = productName;
        product.price = price;
        product.stockQuantity = stockQuantity;
        return product;
    }


}
