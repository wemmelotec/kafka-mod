package com.poc.ordermod.adapters.in.web;

import java.util.UUID;

public record CreateOrderResponse(UUID orderId, String status, String message) {

    public static CreateOrderResponse received(UUID orderId) {
        return new CreateOrderResponse(orderId, "RECEIVED", "Pedido recebido e processado com sucesso.");
    }
}
