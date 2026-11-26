package com.dodo.backendlab.product.service;

import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductListResponse;
import com.dodo.backendlab.product.dto.ProductResponse;
import com.dodo.backendlab.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponse getProduct(Long id) {
        productRepository.findById(id).ifPresentOrElse();
        return null;
    }

    @Override
    public List<ProductListResponse> getProuctList() {
        return List.of();
    }

    @Override
    public void createProduct(ProductCreateRequestDto productCreateRequestDto) {


    }
}
