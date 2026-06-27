package com.poc.ordermod.application.port.in;

import com.poc.ordermod.application.domain.Order;

public interface CreateOrderUseCase {

    Order createOrder(CreateOrderCommand command);
}
