package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    public String sendEmail(String msg) {
        return "Email Sent: " + msg;
    }
}
