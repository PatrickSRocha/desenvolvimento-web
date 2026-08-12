package com.patrick.desenvolvimento_web.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.patrick.desenvolvimento_web.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, UUID>{    
}
