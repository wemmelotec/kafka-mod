package com.poc.ordermod.application.service;

import com.poc.ordermod.application.domain.Order;
import com.poc.ordermod.application.domain.OrderCreatedEvent;
import com.poc.ordermod.application.domain.OrderItem;
import com.poc.ordermod.application.port.in.CreateOrderCommand;
import com.poc.ordermod.application.port.in.CreateOrderUseCase;
import com.poc.ordermod.application.port.out.OrderEventPublisher;
import com.poc.ordermod.util.UseCase;

@UseCase
public class CreateOrderService implements CreateOrderUseCase {

    private static final String ITEM_DESCRIPTION = "Solicitacao de pedido baseada em renda informada";

    private final OrderEventPublisher orderEventPublisher;

    public CreateOrderService(OrderEventPublisher orderEventPublisher) {
        this.orderEventPublisher = orderEventPublisher;
    }

    @Override
    public Order createOrder(CreateOrderCommand command) {
        OrderItem item = new OrderItem(ITEM_DESCRIPTION, command.salario());
        Order order = Order.create(command.cpf(), item);

        orderEventPublisher.publish(OrderCreatedEvent.from(order));

        return order;
    }
}
