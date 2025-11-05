package com.fastfood.api.usecase.order.validation;

import com.fastfood.api.entities.Order;

public interface StatusTransitionValidatonStrategy {
    void validate(Order order);
}
