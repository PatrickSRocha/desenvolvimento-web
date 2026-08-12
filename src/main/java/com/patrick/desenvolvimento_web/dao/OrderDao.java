package com.patrick.desenvolvimento_web.dao;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.patrick.desenvolvimento_web.entity.OrderEntity;
import com.patrick.desenvolvimento_web.exception.NotFoundException;
import com.patrick.desenvolvimento_web.repository.OrderRepository;

@Repository
public class OrderDao {
    
    private final OrderRepository orderRepository;

    public OrderDao(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderEntity findOrderById(UUID orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new NotFoundException("Pedido não encontrado."));
    }

    public Page<OrderEntity> findAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    public void saveOrder(OrderEntity order) {
        orderRepository.save(order);
    }

    public void deleteOrder(UUID orderId) {
        orderRepository.deleteById(orderId);
    }
}
