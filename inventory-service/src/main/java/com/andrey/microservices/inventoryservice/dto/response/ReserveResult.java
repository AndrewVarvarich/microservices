package com.andrey.microservices.inventoryservice.dto.response;

public record ReserveResult(
        ReserveStatus status,
        int reservedQuantity
) {
}