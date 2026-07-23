package com.andrey.microservices.productservice.service;

import com.andrey.microservices.productservice.dto.request.CreateProductRequest;
import com.andrey.microservices.productservice.dto.response.ProductResponse;
import com.andrey.microservices.productservice.dto.request.UpdateProductRequest;

import java.util.List;

public interface ProductService {

    ProductResponse saveProduct(CreateProductRequest product);

    List<ProductResponse> getAllProducts(int from, int size);

    ProductResponse getProductById(String id);

    ProductResponse updateProduct(String id, UpdateProductRequest request);

    void deleteProduct(String id);

}
