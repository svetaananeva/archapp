package com.misis.archapp.notification.listener;

import com.misis.archapp.contract.dto.UserCreatedEvent;
import com.misis.archapp.notification.service.NotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventConsumerListener {

    private final NotificationService notificationService;

    @Autowired
    public EventConsumerListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RabbitListener(queues = "user.events")
    public void handleUserEvent(UserCreatedEvent event) {
        System.out.println("========================================");
        System.out.println("[NotificationService] Received event:");
        System.out.println("User ID: " + event.userId());   // userId, а не id
        System.out.println("User Email: " + event.email());
        System.out.println("User Name: " + event.name());
        System.out.println("========================================");
        notificationService.sendNotification(event);
    }
}