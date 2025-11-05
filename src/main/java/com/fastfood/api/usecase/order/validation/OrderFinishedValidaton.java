package com.fastfood.api.usecase.order.validation;

import com.fastfood.api.commons.exceptions.OrderProcessingException;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.enums.OrderStatus;

public class OrderFinishedValidaton implements StatusTransitionValidatonStrategy {
    @Override
    public void validate(Order order) {
        if (order.getStatus() != OrderStatus.COMPLETED) {
            throw new OrderProcessingException("Order not yet or already COMPLETED");
        }
    }
}
