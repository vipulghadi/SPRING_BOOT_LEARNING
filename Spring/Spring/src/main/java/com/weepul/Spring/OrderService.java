package com.weepul.Spring;

import org.springframework.stereotype.Component;



@Component
public class OrderService {

    private final  NotificationService notificationService;

    OrderService(NotificationService notificationService){
        this.notificationService=notificationService;
    }

    public void placeOrder() {


        notificationService.send();
    }
}