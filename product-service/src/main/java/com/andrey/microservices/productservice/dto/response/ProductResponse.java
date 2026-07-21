package com.andrey.microservices.productservice.dto.response;

import com.andrey.microservices.productservice.model.ProductCategory;

import java.time.LocalDateTime;

public class ProductResponse {

    private String id;

    private String name;
    private String description;
    private Integer price;
    private String sku;
    private ProductCategory category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
