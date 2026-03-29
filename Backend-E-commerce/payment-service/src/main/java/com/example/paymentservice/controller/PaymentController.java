package com.example.paymentservice.controller;


import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @PostMapping
    public PaymentResponse pay(@RequestBody PaymentRequest req) {

        boolean success = Math.random() > 0.3;  // 70% success

        PaymentResponse resp = new PaymentResponse();
        resp.setStatus(success ? "SUCCESS" : "FAILED");

        System.out.println("Payment processed for order " + req.getOrderId()
                + " => " + resp.getStatus());

        return resp;
    }
}

