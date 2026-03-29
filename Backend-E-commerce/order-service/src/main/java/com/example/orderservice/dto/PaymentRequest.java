package com.example.orderservice.dto;

public class PaymentRequest {
    private Double amount;
    private Long orderId;

    public PaymentRequest(Double amount, Long orderId) {
        this.amount = amount;
        this.orderId = orderId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
}
