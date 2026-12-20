package org.example.amazonNotificationSystem;

import org.springframework.stereotype.Component;


@Component("whatsapp")
public class AzWhatsappNOtification implements  AzNotificationService{
    public void send( String msg){
        System.out.println(msg + " (whatsappp msg sent)");
    }
}
