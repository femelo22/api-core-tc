package com.fastfood.api.usecase.order.validation;

import com.fastfood.api.commons.exceptions.OrderProcessingException;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.enums.OrderStatus;

public class OrderCompletedValidation implements StatusTransitionValidatonStrategy {
    @Override
    public void validate(Order order) {
        if (order.getStatus() != OrderStatus.IN_PROGRESS) {
            throw new OrderProcessingException("Order not yet in IN_PROGRESS or already in progressq");
        }
    }
}
