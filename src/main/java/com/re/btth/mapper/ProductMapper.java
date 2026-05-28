package com.re.btth.mapper;

import com.re.btth.dto.request.ProductDtoRequest;
import com.re.btth.dto.response.ProductDtoResponse;
import com.re.btth.entity.Product;

import java.util.List;
import java.util.stream.Collectors;

public class ProductMapper {
    public static ProductDtoResponse toResponse(Product product) {
        return ProductDtoResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .stock(product.getStock())
                .build();
    }

    public static List<ProductDtoResponse> toResponseList(List<Product> products) {
        return products.stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());
    }

    public static Product toEntity(ProductDtoRequest request) {
        return new Product(
                null,
                request.getName(),
                request.getPrice(),
                request.getStock()
        );
    }

    public static Product updateEntity(Product product, ProductDtoRequest request) {
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        return product;
    }

    public static Product updatePrice(Product product, String price) {
        product.setPrice(price);
        return product;
    }
}
