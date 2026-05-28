package com.re.btth.controller;

import com.re.btth.dto.request.ProductDtoRequest;
import com.re.btth.dto.request.ProductPriceRequest;
import com.re.btth.dto.response.ProductDtoResponse;
import com.re.btth.response.ApiResponse;
import com.re.btth.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductDtoResponse>>> getProducts() {
        return ResponseEntity.ok(ApiResponse.response("Products retrieved successfully", productService.getProducts()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDtoResponse>> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(ApiResponse.response("Product retrieved successfully", product)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductDtoResponse>> createProduct(@RequestBody ProductDtoRequest request) {
        return ResponseEntity.ok(ApiResponse.response("Product created successfully", productService.createProduct(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDtoResponse>> updateProduct(@PathVariable Long id, @RequestBody ProductDtoRequest request) {
        return productService.updateProduct(id, request)
                .map(product -> ResponseEntity.ok(ApiResponse.response("Product updated successfully", product)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDtoResponse>> updateProductPrice(@PathVariable Long id, @RequestBody ProductPriceRequest request) {
        return productService.updateProductPrice(id, request.price())
                .map(product -> ResponseEntity.ok(ApiResponse.response("Product price updated successfully", product)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        return productService.deleteProduct(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

}
