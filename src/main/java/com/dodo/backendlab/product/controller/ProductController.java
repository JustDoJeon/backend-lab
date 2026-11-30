package com.dodo.backendlab.product.controller;

import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductResponse;
import com.dodo.backendlab.product.dto.ProductUpdateRequestDto;
import com.dodo.backendlab.product.dto.ProductUpdateResponseDto;
import com.dodo.backendlab.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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


    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable("productId") Long id) {
        ProductResponse productResponse = productService.getProduct(id);

        return new ResponseEntity<>(productResponse, HttpStatus.OK);

    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProduct() {
        List<ProductResponse> productResponse = productService.getAllProducts();

        return new ResponseEntity<>(productResponse, HttpStatus.OK);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductUpdateResponseDto> updateProduct(@PathVariable("productId") Long id, @RequestBody ProductUpdateRequestDto requestDto) {
        ProductUpdateResponseDto response = productService.updateProduct(id, requestDto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
