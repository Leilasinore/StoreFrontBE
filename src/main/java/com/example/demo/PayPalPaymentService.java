package com.example.demo;

import org.springframework.stereotype.Service;

//@Service
public class PayPalPaymentService implements PaymentService{
   @Override
    public  void makePayment(double amount){
        System.out.println("paypal payment");
         System.out.println("amount" + amount);
    }
}
