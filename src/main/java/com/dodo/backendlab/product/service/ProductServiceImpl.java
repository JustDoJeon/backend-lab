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

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product getProduct(Long id) {
       return  productRepository.findById(id).orElseThrow(ProductNotFoundException::new);
    }

    @Override
    public List<Product> getProuctList() {

        return productRepository.findAll();

    }

    @Transactional
    @Override
    public void createProduct(ProductCreateRequestDto productCreateRequestDto) {


        Product newProduct = Product.createProduct(productCreateRequestDto.name(), productCreateRequestDto.price(), productCreateRequestDto.stockQuantity());

        productRepository.save(newProduct);

    }
}
