package com.dodo.backendlab.product.service;

import com.dodo.backendlab.product.domain.Product;
import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductListResponse;
import com.dodo.backendlab.product.dto.ProductResponse;
import com.dodo.backendlab.product.exception.ProductNotFoundException;
import com.dodo.backendlab.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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

    public List<ProductResponse> getProuctList() {

        List<Product> productList = productRepository.findAll();

        List<ProductResponse> list = new ArrayList<>();

        for (Product products : productList) {
            ProductResponse productResponse = ProductResponse.builder()
                    .id(products.getId())
                    .name(products.getProductName())
                    .price(products.getPrice())
                    .stockQuantity(products.getStockQuantity())
                    .build();
            list.add(productResponse);
        }

        return list;

    }

    @Transactional
    @Override
    public void createProduct(ProductCreateRequestDto productCreateRequestDto) {


        Product newProduct = Product.createProduct(productCreateRequestDto.name(), productCreateRequestDto.price(), productCreateRequestDto.stockQuantity());

        productRepository.save(newProduct);

    }
}
