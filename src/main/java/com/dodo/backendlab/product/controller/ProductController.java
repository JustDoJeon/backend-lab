package com.dodo.backendlab.product.controller;

import com.dodo.backendlab.product.domain.Product;
import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductCreateResponseDto;
import com.dodo.backendlab.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/api/products")
@RestController
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<Void> createProduct(@RequestBody @Valid ProductCreateRequestDto dto) {

        productService.createProduct(dto);

        return new ResponseEntity<Void>(HttpStatus.CREATED);

    }
}
