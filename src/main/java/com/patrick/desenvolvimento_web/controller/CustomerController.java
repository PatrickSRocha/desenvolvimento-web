package com.patrick.desenvolvimento_web.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.patrick.desenvolvimento_web.dto.request.CustomerRequest;
import com.patrick.desenvolvimento_web.dto.request.UpdateCustomerRequest;
import com.patrick.desenvolvimento_web.dto.response.CustomerPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.CustomerResponse;
import com.patrick.desenvolvimento_web.enums.FieldCustomerEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;
import com.patrick.desenvolvimento_web.service.CustomerService;

import jakarta.validation.Valid;


@RestController
@Validated
@RequestMapping(value="/customers")
public class CustomerController {
    
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public ResponseEntity<CustomerPageableResponse> pageableCustomer(
        @RequestParam (defaultValue="0") int page,
        @RequestParam (defaultValue="10") int size,
        @RequestParam (defaultValue="DESC") SortEnum sort,
        @RequestParam (defaultValue="NAME") FieldCustomerEnum field) {
        return ResponseEntity
            .ok(customerService.pageableCustomer(page, size, sort, field));
    }
    
    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable UUID customerId) {
        return ResponseEntity
            .ok(customerService.getCustomer(customerId));
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody @Valid CustomerRequest customer) {
        CustomerResponse newCustomer = customerService.createCustomer(customer);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .header("LOCATION", "/customers/" + newCustomer.id())
            .body(newCustomer);
    }

    @PatchMapping("/{customerId}/name")
    public ResponseEntity<Void> updateCustomer(@PathVariable UUID customerId, @RequestBody @Valid UpdateCustomerRequest updateCustomer) {
        customerService.updateCustomer(customerId, updateCustomer);
        return ResponseEntity
            .noContent()
            .build();
    }


    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable UUID customerId){
        customerService.deleteCustomer(customerId);
        return ResponseEntity
            .noContent()
            .build();
    }
}
