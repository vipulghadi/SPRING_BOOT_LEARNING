package com.weepul.Spring;

import org.springframework.stereotype.Component;


@Component
public class SmsService implements  NotificationService {
    public void send(){
        System.out.println("Sending Sms");
    }
}
