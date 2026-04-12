package com.example.demo;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context= SpringApplication.run(StoreApplication.class, args);
        var orderService = context.getBean(OrderService.class );

        var orderService2 = context.getBean(OrderService.class );
        //var orderService = new OrderService( new PayPalPaymentService());
        orderService.placeOrder();
        orderService2.placeOrder();

        var notificationManager = context.getBean(NotificationManagerService.class);
        notificationManager.sendNotification();

        var user = new User();


	}


}
