package com.andrey.microservices.inventoryservice.service;

import com.andrey.microservices.inventoryservice.dto.request.CreateInventoryRequest;
import com.andrey.microservices.inventoryservice.dto.request.UpdateInventoryRequest;
import com.andrey.microservices.inventoryservice.dto.response.InventoryResponse;
import com.andrey.microservices.inventoryservice.dto.response.ReserveResult;

import java.util.List;
import java.util.UUID;

public interface InventoryService {
    InventoryResponse createInventory(CreateInventoryRequest inventory);

    List<InventoryResponse> getAllInventory(int from, int size);

    InventoryResponse getInventoryById(UUID id);

    InventoryResponse updateInventory(UUID id, UpdateInventoryRequest inventory);

    void deleteInventory(UUID id);

    ReserveResult reserve(String productId, int quantity);
}
