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

import com.patrick.desenvolvimento_web.dto.request.OrderRequest;
import com.patrick.desenvolvimento_web.dto.response.OrderPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.OrderResponse;
import com.patrick.desenvolvimento_web.enums.FieldOrderEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;
import com.patrick.desenvolvimento_web.service.OrderService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping(value="/orders")
public class OrderController {
    
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<OrderPageableResponse> pageableOrder(
        @RequestParam (defaultValue="0") int page,
        @RequestParam (defaultValue="10") int size,
        @RequestParam (defaultValue="DESC") SortEnum sort,
        @RequestParam (defaultValue="NAME_CUSTOMER") FieldOrderEnum field) {
        return ResponseEntity
            .ok(orderService.pageableOrder(page, size, sort, field));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable UUID orderId) {
        return ResponseEntity
            .ok(orderService.getOrder(orderId));
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody @Valid OrderRequest order) {
        OrderResponse newOrder = orderService.createOrder(order);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .header("LOCATION", "/orders/" + newOrder.id())
            .body(newOrder);
    }

    @PatchMapping("/{orderId}/process")
    public ResponseEntity<Void> processOrder(@PathVariable UUID orderId) {
        orderService.processOrder(orderId);
        return ResponseEntity
            .noContent()
            .build();
    }

    @DeleteMapping("/{orderId}") 
    public ResponseEntity<Void> deleteOrder(@PathVariable UUID orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity
            .noContent()
            .build();
    }
}
