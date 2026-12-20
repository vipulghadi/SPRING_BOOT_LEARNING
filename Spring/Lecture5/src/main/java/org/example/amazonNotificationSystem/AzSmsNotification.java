package org.example.amazonNotificationSystem;


import org.springframework.stereotype.Component;

@Component
public class AzSmsNotification implements  AzNotificationService{
    public void send(String msg){
        System.out.println(msg+ " (sms sending....)");
    }
}
