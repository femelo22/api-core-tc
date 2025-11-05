package com.fastfood.api.presenters;

import com.fastfood.api.commons.dtos.order.OrderDTO;
import com.fastfood.api.entities.Order;
import org.springframework.data.domain.Page;

public class OrderPresenter {
    public static OrderDTO toOrderDTO(Order order){
        return OrderDTO.fromOrder(order);
    }

    public static Page<OrderDTO> toOrderDTOPage(Page<Order> orders){
        return orders.map(OrderDTO::fromOrder);
    }
}
