package com.andrey.microservices.inventoryservice.controller;

import com.andrey.microservices.inventoryservice.dto.request.CreateInventoryRequest;
import com.andrey.microservices.inventoryservice.dto.request.UpdateInventoryRequest;
import com.andrey.microservices.inventoryservice.dto.response.InventoryResponse;
import com.andrey.microservices.inventoryservice.service.InventoryService;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping
    public List<InventoryResponse> getAllInventory(@PositiveOrZero @RequestParam(defaultValue = "0", required = false)
                                                   int from, @PositiveOrZero @RequestParam(defaultValue = "10",
            required = false) int size) {
        log.info("Request to get inventory with pagination from = {}, size = {}", from, size);
        return inventoryService.getAllInventory(from, size);
    }

    @GetMapping("/{id}")
    public InventoryResponse getInventoryById(@PathVariable UUID id) {
        log.info("Request to get inventory with id: {}", id);
        return inventoryService.getInventoryById(id);
    }

    @PostMapping
    public InventoryResponse createInventory (@RequestBody @Validated CreateInventoryRequest inventoryRequest) {
        log.info("Request to create inventory: {}", inventoryRequest);
        return inventoryService.createInventory(inventoryRequest);
    }

    @PutMapping("/{id}")
    public InventoryResponse updateInventory (@PathVariable UUID id, @RequestBody @Validated UpdateInventoryRequest
                                              inventoryRequest) {
        log.info("Request to update inventory by id: {}", id);
        return inventoryService.updateInventory(id, inventoryRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteInventory (@PathVariable UUID id) {
        log.info("Request to delete inventory by id: {}", id);
        inventoryService.deleteInventory(id);
    }
}
