package com.andrey.microservices.productservice.dto.request;

import com.andrey.microservices.productservice.model.ProductCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductRequest {

    @NotBlank
    private String name;
    @NotBlank
    @Size(min = 1, max = 350)
    private String description;
    @NotNull
    @PositiveOrZero
    private Integer price;
    @NotBlank
    private String sku;
    @NotNull
    private ProductCategory category;


}
