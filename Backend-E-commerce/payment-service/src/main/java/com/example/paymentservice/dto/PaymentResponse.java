package com.example.paymentservice.dto;

public class PaymentResponse {
    private String status; // SUCCESS ou FAILED

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
