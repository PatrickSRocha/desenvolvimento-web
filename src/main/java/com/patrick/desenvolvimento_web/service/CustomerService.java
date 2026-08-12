package com.patrick.desenvolvimento_web.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.patrick.desenvolvimento_web.dao.CustomerDao;
import com.patrick.desenvolvimento_web.dto.request.CustomerRequest;
import com.patrick.desenvolvimento_web.dto.request.UpdateCustomerRequest;
import com.patrick.desenvolvimento_web.dto.response.CustomerPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.CustomerResponse;
import com.patrick.desenvolvimento_web.entity.CustomerEntity;
import com.patrick.desenvolvimento_web.enums.FieldCustomerEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;
import com.patrick.desenvolvimento_web.factory.PageableFactory;
import com.patrick.desenvolvimento_web.mapper.CustomerMapper;
import com.patrick.desenvolvimento_web.mapper.PageableMapper;
import com.patrick.desenvolvimento_web.validation.ApplicationValidations;

@Service
@Transactional
public class CustomerService {
    
    private final CustomerDao customerDao;
    private final CustomerMapper customerMapper;
    private final PageableMapper pageableMapper;
    private final ApplicationValidations applicationValidations;
    private final PageableFactory pageableFactory;

    public CustomerService(
        CustomerDao customerDao, CustomerMapper customerMapper, 
        PageableMapper pageableMapper, ApplicationValidations applicationValidations, 
        PageableFactory pageableFactory) {
        this.customerDao = customerDao;
        this.customerMapper = customerMapper;
        this.pageableMapper = pageableMapper;
        this.applicationValidations = applicationValidations;
        this.pageableFactory = pageableFactory;
    }

    @Transactional(readOnly = true)
    public CustomerPageableResponse pageableCustomer(int page, int size, SortEnum sort, FieldCustomerEnum field) {
        applicationValidations.checkPage(page);
        applicationValidations.checkSize(size);
        Pageable pageable = pageableFactory.createCustomerPageable(page, size, sort, field);
        Page<CustomerEntity> customers = customerDao.findAllCustomers(pageable);
        return pageableMapper.customerPageable(customers, sort, field);
    }

    @Transactional(readOnly = true)
    public CustomerResponse getCustomer(UUID customerId){
        CustomerEntity customer = customerDao.findCustomerById(customerId);
        return customerMapper.entityToResponse(customer);
    }

    public CustomerResponse createCustomer(CustomerRequest request) {
        boolean checkName = customerDao.existsCustomerByName(request.name());
        applicationValidations.checkExistsName(checkName);
        CustomerEntity newCustomer = customerMapper.requestToEntity(request);
        customerDao.saveCustomer(newCustomer);
        return customerMapper.entityToResponse(newCustomer);
    }

    public void updateCustomer(UUID customerId, UpdateCustomerRequest update) {
        boolean checkName = customerDao.existsCustomerByName(update.updateName());
        applicationValidations.checkExistsName(checkName);
        CustomerEntity customer = customerDao.findCustomerById(customerId);
        customer.setName(update.updateName());
        customerDao.saveCustomer(customer);
    }

    public void deleteCustomer(UUID customerId) {
        customerDao.deleteCustomerById(customerId);
    }
}
