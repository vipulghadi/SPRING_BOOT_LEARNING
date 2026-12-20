package org.example.amazonNotificationSystem;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class AzEmailNotification implements  AzNotificationService{
    public void send(String msg){
        System.out.println(msg+" (email sending....)");
    }
}
