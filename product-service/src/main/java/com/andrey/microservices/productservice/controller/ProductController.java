package com.andrey.microservices.productservice.controller;

import com.andrey.microservices.productservice.dto.request.CreateProductRequest;
import com.andrey.microservices.productservice.dto.request.UpdateProductRequest;
import com.andrey.microservices.productservice.dto.response.ProductResponse;
import com.andrey.microservices.productservice.service.ProductService;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductResponse> getAllProducts(@PositiveOrZero @RequestParam(defaultValue = "0", required = false)
                                                int from, @Positive @RequestParam(defaultValue = "10", required = false)
                                                int size) {
        log.info("Request to get products with pagination from={}, size={}", from, size);
        return productService.getAllProducts(from, size);
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById (@PathVariable String id) {
        log.info("Request to get product with id: {}", id);
        return productService.getProductById(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('MANAGER') or hasRole('ADMIN')")
    public ProductResponse createProduct (@RequestBody @Validated CreateProductRequest newProduct) {
        log.info("Request to create product: {}", newProduct);
        return productService.saveProduct(newProduct);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER') or hasRole('ADMIN')")
    public ProductResponse updateProduct (@RequestBody @Validated UpdateProductRequest updateProduct,
                                          @PathVariable String id) {
        log.info("Request to update product by id = {}", id);
        return productService.updateProduct(id, updateProduct);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteProduct (@PathVariable String id) {
        log.info("Request to delete product by id = {}", id);
        productService.deleteProduct(id);
    }
}
