package com.patrick.desenvolvimento_web.dao;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.patrick.desenvolvimento_web.entity.CustomerEntity;
import com.patrick.desenvolvimento_web.exception.NotFoundException;
import com.patrick.desenvolvimento_web.repository.CustomerRepository;

@Repository
public class CustomerDao {
    
    private final CustomerRepository customerRepository;

    public CustomerDao(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerEntity findCustomerById(UUID customerId) {
        return customerRepository.findById(customerId)
            .orElseThrow(() -> new NotFoundException("Cliente não encontrado."));
    }

    public Page<CustomerEntity> findAllCustomers(Pageable pageable) {
        return customerRepository.findAll(pageable);
    }

    public boolean existsCustomerById(UUID customerId) {
        return customerRepository.existsById(customerId);
    }

    public boolean existsCustomerByName(String name) {
        return customerRepository.existsByName(name);
    }

    public List<CustomerEntity> allCustomers() {
        return customerRepository.findAll();
    }

    public void saveCustomer(CustomerEntity customer) {
        customerRepository.save(customer);
    }

    public void deleteCustomerById(UUID customerId) {
        customerRepository.deleteById(customerId);
    }
}
