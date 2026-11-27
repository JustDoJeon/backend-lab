package com.dodo.backendlab.product.service;

import com.dodo.backendlab.product.domain.Product;
import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductListResponse;
import com.dodo.backendlab.product.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    Product getProduct(Long id);

    List<Product> getProuctList();

    void createProduct(ProductCreateRequestDto productCreateRequestDto);

}
