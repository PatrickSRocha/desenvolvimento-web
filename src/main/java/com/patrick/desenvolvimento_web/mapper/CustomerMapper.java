package com.patrick.desenvolvimento_web.mapper;

import org.springframework.stereotype.Component;

import com.patrick.desenvolvimento_web.dto.request.CustomerRequest;
import com.patrick.desenvolvimento_web.dto.response.CustomerResponse;
import com.patrick.desenvolvimento_web.entity.CustomerEntity;

@Component
public class CustomerMapper {
    
    public CustomerEntity requestToEntity(CustomerRequest customer){
        return new CustomerEntity(customer.name());
    }

    public CustomerResponse entityToResponse(CustomerEntity customer) {
        return new CustomerResponse(
            customer.getId(),
            customer.getName(),
            customer.getSince());
    }
}
