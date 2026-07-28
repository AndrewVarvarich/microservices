package com.andrey.microservices.productservice.dto.request;

import com.andrey.microservices.productservice.model.ProductCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateProductRequest {

    @NotBlank(message = "Name must not be blank")
    private String name;
    @NotBlank(message = "Description must not be blank")
    @Size(min = 1, max = 350)
    private String description;
    @NotNull(message = "Price must not be null")
    @PositiveOrZero(message = "Price must be positive or zero")
    private Integer price;
    @NotBlank(message = "Sku must not be blank")
    private String sku;
    @NotNull(message = "Category must not be null")
    private ProductCategory category;

}
