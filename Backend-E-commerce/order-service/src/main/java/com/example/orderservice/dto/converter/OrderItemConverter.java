package com.example.orderservice.dto.converter;


import com.example.orderservice.model.OrderItem;
import com.example.orderservice.dto.OrderItemDto;

import java.util.ArrayList;
import java.util.List;

public class OrderItemConverter {
    public static OrderItemDto toDto(OrderItem order) {
        if (order == null || order.getProductId() == null)
            return null;
        OrderItemDto orderDto = new OrderItemDto();
        orderDto.setProductId(order.getProductId());
        orderDto.setQuantity(order.getQuantity());
        return orderDto;
    }

    public static OrderItem toModel(OrderItemDto orderDto) {
        OrderItem order = new OrderItem();
        order.setProductId(orderDto.getProductId());
        order.setQuantity(orderDto.getQuantity());
        return order;
    }

    public static List<OrderItemDto> toListDto(List<OrderItem> orders) {
        List<OrderItemDto> listDto = new ArrayList<>();
        for (OrderItem order : orders) {
            listDto.add(toDto(order));
        }
        return listDto;
    }
}
