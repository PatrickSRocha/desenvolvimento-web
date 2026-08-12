package com.patrick.desenvolvimento_web.mapper;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.patrick.desenvolvimento_web.dto.response.CustomerPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.CustomerResponse;
import com.patrick.desenvolvimento_web.dto.response.OrderPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.OrderResponse;
import com.patrick.desenvolvimento_web.dto.response.ProductPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.ProductResponse;
import com.patrick.desenvolvimento_web.entity.CustomerEntity;
import com.patrick.desenvolvimento_web.entity.OrderEntity;
import com.patrick.desenvolvimento_web.entity.ProductEntity;
import com.patrick.desenvolvimento_web.enums.FieldCustomerEnum;
import com.patrick.desenvolvimento_web.enums.FieldOrderEnum;
import com.patrick.desenvolvimento_web.enums.FieldProductEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;

@Component
public class PageableMapper {

    private final CustomerMapper customerMapper;
    private final OrderMapper orderMapper;
    private final ProductMapper productMapper;

    public PageableMapper(CustomerMapper customerMapper, OrderMapper orderMapper, ProductMapper productMapper) {
        this.customerMapper = customerMapper;
        this.orderMapper = orderMapper;
        this.productMapper = productMapper;
    }

    public CustomerPageableResponse customerPageable(Page<CustomerEntity> page, SortEnum sort, FieldCustomerEnum field) {
        Page<CustomerResponse> pageResponse = page.map(customerMapper::entityToResponse);
        return new CustomerPageableResponse(
            pageResponse.getNumber(), 
            pageResponse.getTotalPages(), 
            pageResponse.getSize(), 
            pageResponse.getTotalElements(), 
            sort, 
            field, 
            pageResponse.isFirst(), 
            pageResponse.isLast(), 
            pageResponse.isEmpty(), 
            pageResponse.getContent());
    }

    public OrderPageableResponse orderPageable(Page<OrderEntity> page, SortEnum sort, FieldOrderEnum field) {
        Page<OrderResponse> pageResponse = page.map(orderMapper::entityToResponse);
        return new OrderPageableResponse(
            pageResponse.getNumber(), 
            pageResponse.getTotalPages(), 
            pageResponse.getSize(), 
            pageResponse.getTotalElements(), 
            sort, 
            field, 
            pageResponse.isFirst(), 
            pageResponse.isLast(), 
            pageResponse.isEmpty(), 
            pageResponse.getContent());
    }

    public ProductPageableResponse productPageable(Page<ProductEntity> page, SortEnum sort, FieldProductEnum field) {
        Page<ProductResponse> pageResponse = page.map(productMapper::entityToResponse);
        return new ProductPageableResponse(
            pageResponse.getNumber(), 
            pageResponse.getTotalPages(), 
            pageResponse.getSize(), 
            pageResponse.getTotalElements(), 
            sort, 
            field, 
            pageResponse.isFirst(), 
            pageResponse.isLast(), 
            pageResponse.isEmpty(), 
            pageResponse.getContent());
    }
}