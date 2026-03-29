package com.example.orderservice.dto;

import com.example.orderservice.model.OrderItem;
import com.example.orderservice.model.OrderStatus;

import java.util.ArrayList;
import java.util.List;

public class OrderDto {
    private Long id;
    private ClientDto client;
    private OrderStatus status;
    private Double total;
    private List<OrderItem> items = new ArrayList<>();

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ClientDto getClient() {
        return client;
    }

    public void setClient(ClientDto client) {
        this.client = client;
    }

    public List<OrderItem> getItems() {
        return items;
    }
//ProductIds
    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}
