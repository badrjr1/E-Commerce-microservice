package com.example.orderservice.dto;

public class NotificationRequest {
    private String email;
    private String status;
    private Long orderId;
    private double total;
    private String clientName;

    public NotificationRequest(String email, String status, Long orderId, double total, String clientName) {
        this.email = email;
        this.status = status;
        this.orderId = orderId;
        this.total = total;
        this.clientName = clientName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }
}
