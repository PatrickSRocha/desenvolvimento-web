package com.patrick.desenvolvimento_web.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.patrick.desenvolvimento_web.entity.CustomerEntity;

public interface CustomerRepository extends JpaRepository<CustomerEntity, UUID>{
    boolean existsByName(String name);
}
