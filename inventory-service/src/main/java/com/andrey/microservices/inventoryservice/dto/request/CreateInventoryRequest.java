package com.andrey.microservices.inventoryservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class CreateInventoryRequest {

    @NotBlank
    private String productId;

    @NotNull
    @PositiveOrZero
    private Integer availableQuantity;
}
