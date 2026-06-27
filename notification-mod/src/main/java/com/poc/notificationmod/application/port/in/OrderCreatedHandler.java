package com.poc.notificationmod.application.port.in;

import com.poc.notificationmod.adapters.in.messaging.OrderCreatedEvent;

public interface OrderCreatedHandler {

    void handle(OrderCreatedEvent event);
}
