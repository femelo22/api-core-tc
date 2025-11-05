package com.fastfood.api.usecase.order.validation;

import com.fastfood.api.commons.exceptions.OrderProcessingException;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.enums.OrderStatus;
import com.fastfood.api.entities.enums.PaymentStatus;

public class OrderInProgressValidation implements StatusTransitionValidatonStrategy {

    @Override
    public void validate(Order order) {
        OrderStatus currentStatus = order.getStatus();

        if (currentStatus != OrderStatus.RECEIVED || order.getPayment().getStatus() != PaymentStatus.PAID) {
            throw new OrderProcessingException("Order not yet RECEIVED/PAID or already in progress");
        }
    }

}
