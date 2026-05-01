package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceConstructor {
    
    private final EmailService emailService;

    // 2. Constructor Injection (Recommended best practice)
    @Autowired 
    public NotificationServiceConstructor(EmailService emailService) {
        this.emailService = emailService;
    }

    public String notifyUser(String msg) {
        return "[Constructor Injection] " + emailService.sendEmail(msg);
    }
}
