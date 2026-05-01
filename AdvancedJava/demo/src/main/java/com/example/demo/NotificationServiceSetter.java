package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceSetter {
    
    private EmailService emailService;

    // 3. Setter Injection
    @Autowired
    public void setEmailService(EmailService emailService) {
        this.emailService = emailService;
    }

    public String notifyUser(String msg) {
        return "[Setter Injection] " + emailService.sendEmail(msg);
    }
}
