package com.fastfood.api.infrastructure.mappers;


import com.fastfood.api.commons.dtos.order.*;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.OrderItem;
import com.fastfood.api.entities.Payment;
import com.fastfood.api.infrastructure.persistence.entities.OrderEntity;
import com.fastfood.api.infrastructure.persistence.entities.OrderItemEntity;
import com.fastfood.api.infrastructure.persistence.entities.PaymentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.List;


@Mapper(componentModel = "spring", nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public abstract class OrderEntityMapper {

    public abstract OrderEntity orderToOrderEntity(Order order);

    public abstract Order orderEntityToOrder(OrderEntity orderEntity);

    public abstract List<Order> orderEntitiesToOrders(List<OrderEntity> orderEntities);

    public abstract OrderEntity orderDTOToOrderEntity(OrderDTO orderDTO);

    @Mapping(target = "order", ignore = true)
    public abstract OrderItemEntity orderItemDTOToOrderItemEntity(OrderItemDTO orderItemDTO);

    @Mapping(target = "order", ignore = true)
    public abstract OrderItem orderItemEntityToOrderItem(OrderItemEntity orderItemEntity);

    @Mapping(target = "order", ignore = true)
    public abstract Payment paymentEntityToPayment(PaymentEntity paymentEntity);

}