package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    //In tHIS class add one or more methods for creating beans
    //beans can be managed using annotations or using configurations in code, this is that case

    //annotate with bean,, this tells spring this method is a bean producer
    @Bean
    public PaymentService paypal(){
        return new PayPalPaymentService();
    };

    @Bean
    public OrderService orderService(){
        return new OrderService(paypal());
    };
}
