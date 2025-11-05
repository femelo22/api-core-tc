package com.fastfood.api.usecase.order;

import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.enums.OrderStatus;
import com.fastfood.api.gateways.OrderGateway;

import java.math.BigDecimal;

public class CreateOrderUseCase {

    private final OrderGateway orderGateway;

    private CreateOrderUseCase(OrderGateway orderGateway) {
        this.orderGateway = orderGateway;
    }

    public static CreateOrderUseCase build(OrderGateway orderGateway) {
        return new CreateOrderUseCase(orderGateway);
    }

    public Order run(Order order) {
        BigDecimal totalPrice = order.getItems().stream()
                .map(i -> BigDecimal.valueOf(i.getAmount()).multiply(i.getUnitPrice()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalPrice(totalPrice);
        order.setStatus(OrderStatus.RECEIVED);
        return this.orderGateway.create(order);
    }
}
