package com.dodo.backendlab.product.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Table(name = "product")
@Entity
public class Product {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    private Long price;

    private int stockQuantity;

    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;


}
