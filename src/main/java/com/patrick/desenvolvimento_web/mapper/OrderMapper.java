package com.patrick.desenvolvimento_web.mapper;

import org.springframework.stereotype.Component;

import com.patrick.desenvolvimento_web.dto.request.OrderRequest;
import com.patrick.desenvolvimento_web.dto.response.OrderResponse;
import com.patrick.desenvolvimento_web.entity.CustomerEntity;
import com.patrick.desenvolvimento_web.entity.OrderEntity;
import com.patrick.desenvolvimento_web.entity.ProductEntity;

@Component
public class OrderMapper {
    
    private final CustomerMapper customerMapper;
    private final ProductMapper productMapper;
    
    public OrderMapper(CustomerMapper customerMapper, ProductMapper productMapper) {
        this.customerMapper = customerMapper;
        this.productMapper = productMapper;
    }

    public OrderEntity requestToEntity(OrderRequest order, CustomerEntity customer, ProductEntity product){
        return new OrderEntity(
            customer,
            product,
            order.quantity());
    }

    public OrderResponse entityToResponse(OrderEntity order) {
        return new OrderResponse(
            order.getId(),
            customerMapper.entityToResponse(order.getCustomer()),
            productMapper.entityToResponse(order.getProduct()),
            order.getCreatedAt(),
            order.getQuantity(),
            order.getStatus(),
            order.getTotalValue());
    }
}
