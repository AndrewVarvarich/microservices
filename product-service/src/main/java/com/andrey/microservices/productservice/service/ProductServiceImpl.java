package com.andrey.microservices.productservice.service;

import com.andrey.microservices.productservice.dto.request.CreateProductRequest;
import com.andrey.microservices.productservice.dto.request.UpdateProductRequest;
import com.andrey.microservices.productservice.dto.response.ProductResponse;
import com.andrey.microservices.productservice.exception.NotFoundException;
import com.andrey.microservices.productservice.mapper.ProductMapper;
import com.andrey.microservices.productservice.model.Product;
import com.andrey.microservices.productservice.reposiroty.ProductRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService{

    private final ProductRepo repo;
    private final ProductMapper mapper;

    @Override
    public ProductResponse saveProduct(CreateProductRequest product) {
        Product newProduct = mapper.toProduct(product);
        newProduct.setId(UUID.randomUUID().toString());
        Product save = repo.save(newProduct);
        return mapper.toProductResponse(save);
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return mapper.toProductResponseList(repo.findAll());
    }

    @Override
    public ProductResponse getProductById(String id) {
        return mapper.toProductResponse(repo.findById(id).orElseThrow(() -> new NotFoundException(String.format("Product " +
                "with id %s not found", id))));
    }

    @Override
    public ProductResponse updateProduct(String id, UpdateProductRequest request) {
        Product existProduct = repo.findById(id).orElseThrow(() -> new NotFoundException(String.format("Product " +
                "with id %s not found", id)));

        existProduct.setName(request.getName());
        existProduct.setDescription(request.getDescription());
        existProduct.setPrice(request.getPrice());
        existProduct.setSku(request.getSku());
        existProduct.setCategory(request.getCategory());

        Product savedProduct = repo.save(existProduct);

        return mapper.toProductResponse(savedProduct);
    }

    @Override
    public void deleteProduct(String id) {
        repo.deleteById(id);
    }
}
