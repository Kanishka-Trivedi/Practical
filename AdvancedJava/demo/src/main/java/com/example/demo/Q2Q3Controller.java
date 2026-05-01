package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Q2Q3Controller {

    // --- Answer to Q2 ---
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Spring Boot!";
    }

    // --- Answer to Q3 (Demonstrating the 3 Types of DI) ---
    
    @Autowired
    private NotificationServiceField fieldService;

    @Autowired
    private NotificationServiceConstructor constructorService;

    @Autowired
    private NotificationServiceSetter setterService;

    @GetMapping("/notify")
    public String sendNotification() {
        String msg = "Test";
        
        // Call notificationService.sendEmail("Test") equivalent for all 3 variations:
        String result1 = fieldService.notifyUser(msg);
        String result2 = constructorService.notifyUser(msg);
        String result3 = setterService.notifyUser(msg);
        
        return result1 + "<br>" + result2 + "<br>" + result3;
    }
}
