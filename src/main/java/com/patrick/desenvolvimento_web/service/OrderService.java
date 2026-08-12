package com.patrick.desenvolvimento_web.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.patrick.desenvolvimento_web.dao.CustomerDao;
import com.patrick.desenvolvimento_web.dao.OrderDao;
import com.patrick.desenvolvimento_web.dao.ProductDao;
import com.patrick.desenvolvimento_web.dto.request.OrderRequest;
import com.patrick.desenvolvimento_web.dto.response.OrderPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.OrderResponse;
import com.patrick.desenvolvimento_web.entity.CustomerEntity;
import com.patrick.desenvolvimento_web.entity.OrderEntity;
import com.patrick.desenvolvimento_web.entity.ProductEntity;
import com.patrick.desenvolvimento_web.enums.FieldOrderEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;
import com.patrick.desenvolvimento_web.enums.StatusEnum;
import com.patrick.desenvolvimento_web.factory.PageableFactory;
import com.patrick.desenvolvimento_web.mapper.OrderMapper;
import com.patrick.desenvolvimento_web.mapper.PageableMapper;
import com.patrick.desenvolvimento_web.validation.ApplicationValidations;

@Service
@Transactional
public class OrderService {

    private final OrderDao orderDao;
    private final CustomerDao customerDao;
    private final ProductDao productDao;
    private final OrderMapper orderMapper;
    private final PageableMapper pageableMapper;
    private final ApplicationValidations applicationValidations;
    private final PageableFactory pageableFactory;
    
    public OrderService(
        OrderDao orderDao, CustomerDao customerDao, 
        ProductDao productDao, OrderMapper orderMapper, 
        PageableMapper pageableMapper, ApplicationValidations applicationValidations, 
        PageableFactory pageableFactory) {
        this.orderDao = orderDao;
        this.customerDao = customerDao;
        this.productDao = productDao;
        this.orderMapper = orderMapper;
        this.pageableMapper = pageableMapper;
        this.applicationValidations = applicationValidations;
        this.pageableFactory = pageableFactory;
    }

    @Transactional(readOnly = true)
    public OrderPageableResponse pageableOrder(int page, int size, SortEnum sort, FieldOrderEnum field) {
        applicationValidations.checkPage(page);
        applicationValidations.checkSize(size);
        Pageable pageable = pageableFactory.createOrderPageable(page, size, sort, field);
        Page<OrderEntity> orders = orderDao.findAllOrders(pageable);
        return pageableMapper.orderPageable(orders, sort, field);
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrder(UUID orderId) {
        OrderEntity order = orderDao.findOrderById(orderId);
        return orderMapper.entityToResponse(order);
    }

    public OrderResponse createOrder(OrderRequest request) {
        CustomerEntity customer = customerDao.findCustomerById(request.customerId());
        ProductEntity product = productDao.findProductById(request.productId());
        OrderEntity order = orderMapper.requestToEntity(request, customer, product);
        orderDao.saveOrder(order);
        return orderMapper.entityToResponse(order);
    }

    public void processOrder(UUID orderId) {
        OrderEntity order = orderDao.findOrderById(orderId);
        applicationValidations.checkStatusProcess(order.getStatus());
        ProductEntity product = order.getProduct();
        product.removeQuantity(order.getQuantity());
        order.setStatus(StatusEnum.PROCESS);
        productDao.saveProduct(product);
        orderDao.saveOrder(order);
    }

    public void deleteOrder(UUID orderId) {
        orderDao.deleteOrder(orderId);
    }
}
