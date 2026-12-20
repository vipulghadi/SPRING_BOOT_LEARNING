package org.example.service;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class UpiPaymentService implements  PaymentService {
    public void pay(double amount){
    System.out.println("paying via UPI: "+ amount);
}
}
