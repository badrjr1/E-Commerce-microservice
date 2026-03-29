package com.example.orderservice.dto.converter;

import com.example.orderservice.dto.OrderDto;
import com.example.orderservice.model.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderConverter {
    public static OrderDto toDto(Order order) {
        if (order == null || order.getId() == null)
            return null;
        OrderDto orderDto = new OrderDto();
        orderDto.setId(order.getId());
        orderDto.setClient(ClientConverter.toDto(order.getClient()));
        orderDto.setStatus(order.getStatus());
        orderDto.setTotal(order.getTotal());
        orderDto.setItems(order.getProductId());
        return orderDto;
    }

    public static Order toModel(OrderDto orderDto) {
        Order order = new Order();
        order.setClient(ClientConverter.toModel(orderDto.getClient()));
        order.setStatus(orderDto.getStatus());
        order.setTotal(orderDto.getTotal());
        order.setProductIds(orderDto.getItems());
        return order;
    }

    public static List<OrderDto> toListDto(List<Order> orders) {
        List<OrderDto> listDto = new ArrayList<>();
        for (Order order : orders) {
            listDto.add(toDto(order));
        }
        return listDto;
    }
}
