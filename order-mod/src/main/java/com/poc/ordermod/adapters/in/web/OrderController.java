package com.poc.ordermod.adapters.in.web;

import com.poc.ordermod.application.domain.Order;
import com.poc.ordermod.application.port.in.CreateOrderCommand;
import com.poc.ordermod.application.port.in.CreateOrderUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;

    public OrderController(CreateOrderUseCase createOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> create(@Valid @RequestBody CreateOrderRequest request) {
        Order order = createOrderUseCase.createOrder(new CreateOrderCommand(request.cpf(), request.salario()));
        return ResponseEntity.status(HttpStatus.CREATED).body(CreateOrderResponse.received(order.id()));
    }
}
