package com.example.notificationservice.controller;

import com.example.notificationservice.dto.NotificationRequest;
import com.example.notificationservice.service.EmailService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final EmailService service;

    public NotificationController(EmailService service) {
        this.service = service;
    }

    @PostMapping
    public String sendMail(@RequestBody NotificationRequest req) {

        service.sendEmail(req);

        return "EMAIL SENT SUCCESSFULLY";
    }
}
