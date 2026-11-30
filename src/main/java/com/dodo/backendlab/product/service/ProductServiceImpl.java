package com.dodo.backendlab.product.service;

import com.dodo.backendlab.product.domain.Product;
import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductResponse;
import com.dodo.backendlab.product.dto.ProductUpdateRequestDto;
import com.dodo.backendlab.product.dto.ProductUpdateResponseDto;
import com.dodo.backendlab.product.exception.ProductNotFoundException;
import com.dodo.backendlab.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponse getProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow(ProductNotFoundException::new);
        ProductResponse productResponse = ProductResponse.builder()
                .id(product.getId())
                .name(product.getProductName())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .build();

        return productResponse;

    }


    @Override
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(product -> ProductResponse.from(product))
                .toList();

    }

    @Transactional
    @Override
    public void createProduct(ProductCreateRequestDto productCreateRequestDto) {


        Product newProduct = Product.createProduct(productCreateRequestDto.name(), productCreateRequestDto.price(), productCreateRequestDto.stockQuantity());

        productRepository.save(newProduct);

    }

    @Transactional
    @Override
    public ProductUpdateResponseDto updateProduct(Long id, ProductUpdateRequestDto productUpdateRequestDto) {

        Product existProduct = productRepository.findById(id).orElseThrow(ProductNotFoundException::new);

        Product newProduct = Product.updateProduct(existProduct, productUpdateRequestDto);

        ProductUpdateResponseDto responseDto = ProductUpdateResponseDto.from(newProduct);


        return responseDto;
    }
}
