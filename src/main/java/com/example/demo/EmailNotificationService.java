package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailNotificationService implements NotificationService{

    @Override
    public void sendMessage(String message) {
        System.out.println("mesage from email" + message);
    }
}
