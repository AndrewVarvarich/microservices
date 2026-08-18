package com.andrey.microservices.inventoryservice.service;

import com.andrey.microservices.inventoryservice.dto.request.CreateInventoryRequest;
import com.andrey.microservices.inventoryservice.dto.request.UpdateInventoryRequest;
import com.andrey.microservices.inventoryservice.dto.response.InventoryResponse;
import com.andrey.microservices.inventoryservice.dto.response.ReserveResult;
import com.andrey.microservices.inventoryservice.dto.response.ReserveStatus;
import com.andrey.microservices.inventoryservice.exception.NotFoundException;
import com.andrey.microservices.inventoryservice.mapper.InventoryMapper;
import com.andrey.microservices.inventoryservice.model.Inventory;
import com.andrey.microservices.inventoryservice.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final InventoryMapper mapper;
    private final InventoryRepository repository;

    @Override
    public InventoryResponse createInventory(CreateInventoryRequest inventory) {
        Inventory newInventory = mapper.toInventory(inventory);

        newInventory.setReservedQuantity(0);
        Inventory saved = repository.save(newInventory);
        log.info("Saved inventory from DB: {}", saved);

        InventoryResponse inventoryResponse = mapper.toInventoryResponse(saved);
        log.info("Response after mapping: {}", inventoryResponse);

        return inventoryResponse;
    }

    @Override
    public List<InventoryResponse> getAllInventory(int from, int size) {
        Pageable pageable = PageRequest.of(from / size, size);

        log.info("Get all inventory with pagination from={}, size={}", from, size);

        Page<Inventory> inventoryPage = repository.findAll(pageable);

        return mapper.toInventoryResponseList(inventoryPage.getContent());
    }

    @Override
    public InventoryResponse getInventoryById(UUID id) {
        return mapper.toInventoryResponse(repository.findById(id).orElseThrow(() -> new NotFoundException(String.format(
                "Inventory with id %s not found", id))));
    }

    @Override
    public InventoryResponse updateInventory(UUID id, UpdateInventoryRequest inventory) {
        Inventory existInventory = repository.findById(id).orElseThrow(() -> new NotFoundException(String.format(
                "Inventory with id %s not found", id)));

        existInventory.setAvailableQuantity(inventory.getAvailableQuantity());
        existInventory.setReservedQuantity(inventory.getReservedQuantity());

        Inventory savedInventory = repository.save(existInventory);
        log.info("Updated product: {}", savedInventory);

        return mapper.toInventoryResponse(savedInventory);
    }

    @Override
    public void deleteInventory(UUID id) {
        Inventory existInventory = repository.findById(id).orElseThrow(() -> new NotFoundException(String.format(
                "Inventory with id %s not found", id)));

        repository.deleteById(id);
    }

    @Override
    @Transactional
    public ReserveResult reserve(String productId, int quantity) {

        Inventory inventory = repository.findByProductId(productId).orElseThrow(() -> new NotFoundException(
                String.format("Inventory for product %s not found", productId)));

        if (quantity <= 0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        if (quantity > inventory.getAvailableQuantity()) {
            return new ReserveResult(
                    ReserveStatus.INSUFFICIENT_STOCK,
                    0
            );
        }

        inventory.setReservedQuantity(inventory.getReservedQuantity() + quantity);
        inventory.setAvailableQuantity(inventory.getAvailableQuantity() - quantity);

        return new ReserveResult(
                ReserveStatus.RESERVED,
                quantity
        );
    }
}
