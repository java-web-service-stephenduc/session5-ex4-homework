package com.re.btth.service.impl;

import com.re.btth.dto.request.ProductDtoRequest;
import com.re.btth.dto.response.ProductDtoResponse;
import com.re.btth.mapper.ProductMapper;
import com.re.btth.entity.Product;
import com.re.btth.repository.ProductRepository;
import com.re.btth.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public List<ProductDtoResponse> getProducts() {
        return ProductMapper.toResponseList(productRepository.findAll());
    }

    public Optional<ProductDtoResponse> getProductById(Long id) {
        return productRepository.findById(id)
                .map(ProductMapper::toResponse);
    }

    public ProductDtoResponse createProduct(ProductDtoRequest request) {
        Product savedProduct = productRepository.save(ProductMapper.toEntity(request));
        return ProductMapper.toResponse(savedProduct);
    }

    public Optional<ProductDtoResponse> updateProduct(Long id, ProductDtoRequest request) {
        return productRepository.findById(id)
                .map(product -> ProductMapper.updateEntity(product, request))
                .map(productRepository::save)
                .map(ProductMapper::toResponse);
    }

    public Optional<ProductDtoResponse> updateProductPrice(Long id, String price) {
        return productRepository.findById(id)
                .map(product -> ProductMapper.updatePrice(product, price))
                .map(productRepository::save)
                .map(ProductMapper::toResponse);
    }

    public boolean deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            return false;
        }
        productRepository.deleteById(id);
        return true;
    }
}
