package com.poc.ordermod.application.port.out;

import com.poc.ordermod.application.domain.OrderCreatedEvent;

public interface OrderEventPublisher {

    void publish(OrderCreatedEvent event);
}
