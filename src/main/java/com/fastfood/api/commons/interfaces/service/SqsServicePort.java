package com.fastfood.api.commons.interfaces.service;

import com.fastfood.api.commons.dtos.order.OrderCheckoutRequestDTO;

public interface SqsServicePort {
    void publishQueue(OrderCheckoutRequestDTO dto);
}
