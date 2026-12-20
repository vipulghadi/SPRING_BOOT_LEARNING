package org.example.service;

import org.springframework.stereotype.Component;

@Component
public class CardPaymentService implements PaymentService {
    public void pay(double amount){
        System.out.println("paying via Card: "+ amount);
    }
}
