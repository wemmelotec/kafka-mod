package com.poc.notificationmod.application.port.out;

import com.poc.notificationmod.application.domain.Notification;

public interface NotificationSender {

    void send(Notification notification);
}
