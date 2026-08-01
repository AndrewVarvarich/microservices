package com.andrey.microservices.productservice.service;

import com.andrey.microservices.productservice.dto.request.CreateProductRequest;
import com.andrey.microservices.productservice.dto.request.UpdateProductRequest;
import com.andrey.microservices.productservice.dto.response.ProductResponse;
import com.andrey.microservices.productservice.exception.NotFoundException;
import com.andrey.microservices.productservice.mapper.ProductMapper;
import com.andrey.microservices.productservice.model.Product;
import com.andrey.microservices.productservice.reposiroty.ProductRepo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService{

    private final ProductRepo repo;
    private final ProductMapper mapper;

    @Override
    public ProductResponse saveProduct(CreateProductRequest product) {
        Product newProduct = mapper.toProduct(product);

        Product saved = repo.save(newProduct);
        log.info("Saved product from DB: {}", saved);

        ProductResponse response = mapper.toProductResponse(saved);
        log.info("Response after mapping: {}", response);

        return response;
    }

    @Override
    public List<ProductResponse> getAllProducts(int from, int size) {
        Pageable pageable = PageRequest.of(from / size, size);

        log.info("Get all products with pagination from={}, size={}", from, size);

        Page<Product> productPage = repo.findAll(pageable);

        return mapper.toProductResponseList(productPage.getContent());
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
        Product existProduct = repo.findById(id).orElseThrow(() -> new NotFoundException(String.format("Product " +
                "with id %s not found", id)));

        repo.deleteById(id);
    }
}
