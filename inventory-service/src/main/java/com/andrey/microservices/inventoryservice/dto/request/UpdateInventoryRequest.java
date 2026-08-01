package com.andrey.microservices.inventoryservice.dto.request;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class UpdateInventoryRequest {

    @PositiveOrZero
    private Integer availableQuantity;

    @PositiveOrZero
    private Integer reservedQuantity;
}
