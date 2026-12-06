package com.dodo.backendlab.product.service;

import com.dodo.backendlab.product.domain.Product;
import com.dodo.backendlab.product.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    ProductResponse getProduct(Long id);

    List<ProductResponse> getAllProducts();

    void createProduct(ProductCreateRequestDto productCreateRequestDto);

    ProductResponse updateProduct(Long id, ProductUpdateRequestDto productUpdateRequestDto);

    void deleteProduct(Long id);

    ProductPageResponse getProducts(int page, int size,String name);
}
