package com.example.orderservice.dto;

public class PaymentResponse {
    private String status;  // SUCCESS / FAILED

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
