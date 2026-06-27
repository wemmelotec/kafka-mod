package com.poc.notificationmod.application.service;

import com.poc.notificationmod.adapters.in.messaging.OrderCreatedEvent;
import com.poc.notificationmod.application.domain.Notification;
import com.poc.notificationmod.application.port.in.OrderCreatedHandler;
import com.poc.notificationmod.application.port.out.NotificationSender;
import org.springframework.stereotype.Service;

@Service
public class OrderCreatedHandlerService implements OrderCreatedHandler {

    private final NotificationSender notificationSender;

    public OrderCreatedHandlerService(NotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }

    @Override
    public void handle(OrderCreatedEvent event) {
        Notification notification = Notification.from(event);
        notificationSender.send(notification);
    }
}
