package com.patrick.desenvolvimento_web.mapper;

import org.springframework.stereotype.Component;

import com.patrick.desenvolvimento_web.dto.request.ProductRequest;
import com.patrick.desenvolvimento_web.dto.response.ProductResponse;
import com.patrick.desenvolvimento_web.entity.ProductEntity;

@Component
public class ProductMapper {
    
    public ProductEntity requestToEntity(ProductRequest product){
        return new ProductEntity(
            product.name(),
            product.price(),
            product.quantity());
    }

    public ProductResponse entityToResponse(ProductEntity product) {
        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getPrice(),
            product.getQuantity(),
            product.getStock());
    }
}
