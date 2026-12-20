package org.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class OrderService {
    @Autowired
    private  PaymentService p;


    public void placeOrder(double amnt){
        System.out.println("placing order");
        p.pay(amnt);
    }
}
