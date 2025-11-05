package com.fastfood.api.usecase.order;

import com.fastfood.api.commons.dtos.order.OrderFilter;
import com.fastfood.api.entities.Order;
import com.fastfood.api.gateways.OrderGateway;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class FindAllByFilterOrderUseCase {

    private final OrderGateway orderGateway;

    private FindAllByFilterOrderUseCase(OrderGateway orderGateway) {
        this.orderGateway = orderGateway;
    }

    public static FindAllByFilterOrderUseCase build(OrderGateway orderGateway){
        return new FindAllByFilterOrderUseCase(orderGateway);
    }

    public Page<Order> run(OrderFilter filter, Pageable pageable) {
        return orderGateway.findAllByFilter(filter, pageable);
    }
}
