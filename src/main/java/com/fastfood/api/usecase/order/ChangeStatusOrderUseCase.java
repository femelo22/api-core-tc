package com.fastfood.api.usecase.order;

import com.fastfood.api.commons.exceptions.NotFoundException;
import com.fastfood.api.commons.exceptions.OrderProcessingException;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.enums.OrderStatus;
import com.fastfood.api.gateways.OrderGateway;
import com.fastfood.api.usecase.order.validation.StatusValidationStrategyBuilder;

public class ChangeStatusOrderUseCase {

    private final OrderGateway orderGateway;

    private ChangeStatusOrderUseCase(OrderGateway orderGateway) {
        this.orderGateway = orderGateway;
    }

    public static ChangeStatusOrderUseCase build(OrderGateway orderGateway){
        return new ChangeStatusOrderUseCase(orderGateway);
    }

    public void run(Long orderId, OrderStatus nextStatus){
        Order order = this.orderGateway.findById(orderId);
        if(order == null)
            throw new NotFoundException(String.format("Order with id [%s] not found", orderId));

        StatusValidationStrategyBuilder.build(nextStatus).validate(order);
        order.setStatus(nextStatus);
        this.orderGateway.save(order);
    }
}
