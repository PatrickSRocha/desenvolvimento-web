package com.patrick.desenvolvimento_web.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.patrick.desenvolvimento_web.entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, UUID>{ 
    boolean existsByName(String name);
}
