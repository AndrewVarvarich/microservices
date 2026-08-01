package com.andrey.microservices.inventoryservice.mapper;

import com.andrey.microservices.inventoryservice.dto.request.CreateInventoryRequest;
import com.andrey.microservices.inventoryservice.dto.request.UpdateInventoryRequest;
import com.andrey.microservices.inventoryservice.dto.response.InventoryResponse;
import com.andrey.microservices.inventoryservice.model.Inventory;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    Inventory toInventory (CreateInventoryRequest product);

    Inventory toInventory (UpdateInventoryRequest product);

    InventoryResponse toInventoryResponse (Inventory product);

    List<InventoryResponse> toInventoryResponseList (List<Inventory> list);
}
