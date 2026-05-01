package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceField {
    
    // 1. Field Injection
    @Autowired
    private EmailService emailService;

    public String notifyUser(String msg) {
        return "[Field Injection] " + emailService.sendEmail(msg);
    }
}
