package org.example.amazonNotificationSystem;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component
public class NotificationManager {
    private AzNotificationService notificationService;

    public NotificationManager(@Qualifier("whatsapp") AzNotificationService notificationService){
        this.notificationService=notificationService;

    }

    public void sendNotification(String msg){
        notificationService.send(msg);
    }
}
