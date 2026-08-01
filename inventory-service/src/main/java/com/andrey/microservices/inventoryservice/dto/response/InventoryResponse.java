package com.andrey.microservices.inventoryservice.dto.response;

import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@ToString
public class InventoryResponse {

    private UUID id;

    private String productId;

    private Integer availableQuantity;

    private Integer reservedQuantity;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
