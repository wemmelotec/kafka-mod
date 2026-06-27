package com.poc.ordermod.application.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record Order(UUID id, String cpf, List<OrderItem> items, Instant createdAt) {

    public static Order create(String cpf, OrderItem item) {
        return new Order(UUID.randomUUID(), cpf, List.of(item), Instant.now());
    }

    public BigDecimal totalValue() {
        return items.stream()
                .map(OrderItem::value)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
