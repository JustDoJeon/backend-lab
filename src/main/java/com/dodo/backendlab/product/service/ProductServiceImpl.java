package com.dodo.backendlab.product.service;

import com.dodo.backendlab.product.domain.Product;
import com.dodo.backendlab.product.dto.ProductCreateRequestDto;
import com.dodo.backendlab.product.dto.ProductPageResponse;
import com.dodo.backendlab.product.dto.ProductResponse;
import com.dodo.backendlab.product.dto.ProductUpdateRequestDto;
import com.dodo.backendlab.product.exception.ProductNotFoundException;
import com.dodo.backendlab.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
        ProductResponse productResponse = ProductResponse.from(product);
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
    public ProductResponse updateProduct(
            Long id, ProductUpdateRequestDto dto) {

        Product existProduct = productRepository.findById(id)
                .orElseThrow(ProductNotFoundException::new);

        existProduct.updateProduct(
                dto.productName(),
                dto.price()
        );

        productRepository.flush();

        return ProductResponse.from(existProduct);
    }

    @Transactional
    @Override
    public void deleteProduct(Long id) {
        Product existProduct = productRepository.findById(id)
                .orElseThrow(ProductNotFoundException::new);

        productRepository.delete(existProduct);

    }

    @Override
    public ProductPageResponse getProducts(int page, int size, String name,int minPrice, int maxPrice) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        Page<Product> productPage;

        if (name == null || name.isBlank()) {
            productPage =
                    productRepository.findAll(pageable);
        } else {
            productPage =
                    productRepository.findByProductNameContaining(name, pageable);
        }
        Page<ProductResponse> productResponsePage =
                productPage.map(ProductResponse::from);

        return ProductPageResponse.from(productResponsePage);
    }
}
