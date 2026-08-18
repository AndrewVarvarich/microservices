package com.andrey.microservices.productservice.mapper;

import com.andrey.microservices.productservice.dto.request.CreateProductRequest;
import com.andrey.microservices.productservice.dto.request.UpdateProductRequest;
import com.andrey.microservices.productservice.dto.response.ProductResponse;
import com.andrey.microservices.productservice.model.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toProduct (CreateProductRequest product);

    Product toProduct (UpdateProductRequest product);

    ProductResponse toProductResponse (Product product);

    List<ProductResponse> toProductResponseList (List<Product> list);
}
