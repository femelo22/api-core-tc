package com.fastfood.api.usecase.order.validation;

import com.fastfood.api.commons.exceptions.OrderProcessingException;
import com.fastfood.api.entities.enums.OrderStatus;

import java.util.Map;

public class StatusValidationStrategyBuilder {
    private static final Map<OrderStatus, StatusTransitionValidatonStrategy> strategies = Map.of(
            OrderStatus.RECEIVED, new OrderReceivedStatusValidation(),
            OrderStatus.IN_PROGRESS, new OrderInProgressValidation(),
            OrderStatus.COMPLETED, new OrderCompletedValidation(),
            OrderStatus.FINISHED, new OrderFinishedValidaton()
    );

    public static StatusTransitionValidatonStrategy build(OrderStatus status) {
        StatusTransitionValidatonStrategy strategy = strategies.get(status);
        if(strategy == null)
            throw new OrderProcessingException(String.format("Order status [%s] not valid", status));
        return strategy;
    }
}
