package com.example.orderservice.service;

import com.example.orderservice.dto.ClientDto;
import com.example.orderservice.dto.OrderDto;
import com.example.orderservice.model.OrderItem;
import com.example.orderservice.model.OrderStatus;

import java.util.List;

public interface IOrderService {
    String createOrder(ClientDto client, List<OrderItem> productIds);
    List<OrderDto> getAllOrders();
    void updateStatus(Long orderId, OrderStatus status);
    OrderDto getOrderById(Long orderId);
    void deleteOrderById(Long orderId);
}
