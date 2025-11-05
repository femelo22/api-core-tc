package com.fastfood.api.usecase.order.validation;

import com.fastfood.api.commons.exceptions.OrderProcessingException;
import com.fastfood.api.entities.Order;

public class OrderReceivedStatusValidation implements StatusTransitionValidatonStrategy {
    @Override
    public void validate(Order order) {
        if (order.getStatus() != null) {
            throw new OrderProcessingException("Order already processed");
        }
    }
}
