package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class NotificationManagerService {
    public NotificationService notificationService;
    public NotificationManagerService(NotificationService notificationService){
        this.notificationService = notificationService;
    }

   public  void sendNotification(){
        this.notificationService.sendMessage("message from email");
    }

}
