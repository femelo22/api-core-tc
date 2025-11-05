package com.fastfood.api.controllers;

import com.fastfood.api.commons.dtos.order.OrderCheckoutRequestDTO;
import com.fastfood.api.commons.dtos.order.OrderDTO;
import com.fastfood.api.commons.dtos.order.OrderFilter;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.enums.OrderStatus;
import com.fastfood.api.gateways.OrderGateway;
import com.fastfood.api.presenters.OrderPresenter;
import com.fastfood.api.usecase.order.ChangeStatusOrderUseCase;
import com.fastfood.api.usecase.order.CreateOrderUseCase;
import com.fastfood.api.usecase.order.FindAllByFilterOrderUseCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final FindAllByFilterOrderUseCase findAllByFilterOrderUseCase;
    private final ChangeStatusOrderUseCase changeStatusOrderUseCase;

    private OrderController(DataSource dataSource) {
        OrderGateway orderGateway = OrderGateway.build(dataSource);
        this.createOrderUseCase = CreateOrderUseCase.build(orderGateway);
        this.findAllByFilterOrderUseCase = FindAllByFilterOrderUseCase.build(orderGateway);
        this.changeStatusOrderUseCase = ChangeStatusOrderUseCase.build(orderGateway);
    }

    public static OrderController build(DataSource dataSource) {
        return new OrderController(dataSource);
    }

    public OrderDTO createCheckoutOrder(OrderDTO order) {
        Order newOrder = this.createOrderUseCase.run(order.toOrder());
        return OrderPresenter.toOrderDTO(newOrder);
    }

    public Page<OrderDTO> findAllByFilter(OrderFilter orderFilter, Pageable pageable) {
        Page<Order> orders = this.findAllByFilterOrderUseCase.run(orderFilter, pageable);
        return OrderPresenter.toOrderDTOPage(orders);
    }

    public void changeStatus(Long orderId, OrderStatus nextStatus) {
        this.changeStatusOrderUseCase.run(orderId, nextStatus);
    }
}
