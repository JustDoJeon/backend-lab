package com.dodo.backendlab.product.controller;

import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductPageResponse;
import com.dodo.backendlab.product.dto.ProductResponse;
import com.dodo.backendlab.product.dto.ProductUpdateRequestDto;
import com.dodo.backendlab.product.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

//    @GetMapping
//    public ResponseEntity<List<ProductResponse>> getAllProduct() {
//        List<ProductResponse> productResponse = productService.getAllProducts();
//
//        return new ResponseEntity<>(productResponse, HttpStatus.OK);
//    }

    @PatchMapping("/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable("productId") Long id, @Valid @RequestBody ProductUpdateRequestDto requestDto) {
        return ResponseEntity.ok(
                productService.updateProduct(id, requestDto)
        );
    }

        @DeleteMapping("/{productId}")
        public ResponseEntity<Void> deleteProduct(@PathVariable("productId") Long id) {
             productService.deleteProduct(id);

             return ResponseEntity.noContent().build();

    }

    //페이징 처리
    @GetMapping
    public ResponseEntity<ProductPageResponse> getProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) int minPrice,
            @RequestParam(required = false) int maxPrice,
            @RequestParam(defaultValue = "0")
            @Min(0) int page,

            @RequestParam(defaultValue = "10")
            @Min(1) @Max(100) int size
    ) {
        return ResponseEntity.ok(
                productService.getProducts(page, size, name,minPrice,maxPrice)
        );
    }


}
