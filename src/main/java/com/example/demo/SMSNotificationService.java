package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class SMSNotificationService implements NotificationService{
    @Override
    public void sendMessage(String message) {
        System.out.println("SMS notification" + message);
    }
}
