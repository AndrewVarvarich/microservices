package com.andrey.microservices.inventoryservice.grpc;

import com.andrey.microservices.inventoryservice.dto.response.ReserveResult;
import com.andrey.microservices.inventoryservice.dto.response.ReserveStatus;
import com.andrey.microservices.inventoryservice.exception.NotFoundException;
import com.andrey.microservices.inventoryservice.service.InventoryService;
import inventory_service.Inventory;
import inventory_service.InventoryServiceGrpc;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class InventoryGrpcService extends InventoryServiceGrpc.InventoryServiceImplBase {

    private final InventoryService inventoryService;
    @Override
    public void reserve(Inventory.ReserveRequest request,
                        StreamObserver<Inventory.ReserveResponse> responseObserver) {

        String productId = request.getProductId();
        int quantity = request.getQuantity();

        try {

            ReserveResult reserveResult = inventoryService.reserve(productId, quantity);

            Inventory.ReserveResponse response = Inventory.ReserveResponse.newBuilder()
                    .setStatus(getStatus(reserveResult.status()))
                    .setReservedQuantity(reserveResult.reservedQuantity())
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (NotFoundException exp) {
            StatusRuntimeException grpcError = Status.NOT_FOUND
                    .withDescription(exp.getMessage())
                    .asRuntimeException();

            responseObserver.onError(grpcError);
        } catch (IllegalArgumentException exp) {
            StatusRuntimeException grpcError = Status.INVALID_ARGUMENT
                    .withDescription(exp.getMessage())
                    .asRuntimeException();

            responseObserver.onError(grpcError);
        }
    }

    private
    Inventory.ReserveStatus getStatus(ReserveStatus status) {

        switch (status) {
            case RESERVED -> {
                return Inventory.ReserveStatus.RESERVED;
            }
            case INSUFFICIENT_STOCK -> {
                return Inventory.ReserveStatus.INSUFFICIENT_STOCK;
            }
            default -> throw new IllegalStateException("Unexpected value: " + status);
        }
    }
}
