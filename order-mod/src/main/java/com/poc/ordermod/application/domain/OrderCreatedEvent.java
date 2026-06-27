package com.poc.ordermod.application.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OrderCreatedEvent(UUID orderId, String cpf, BigDecimal totalValue, Instant occurredAt) {

    public static OrderCreatedEvent from(Order order) {
        return new OrderCreatedEvent(order.id(), order.cpf(), order.totalValue(), order.createdAt());
    }
}
