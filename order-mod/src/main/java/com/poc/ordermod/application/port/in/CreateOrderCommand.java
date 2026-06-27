package com.poc.ordermod.application.port.in;

import java.math.BigDecimal;

public record CreateOrderCommand(String cpf, BigDecimal salario) {
}
