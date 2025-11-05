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
public abstract class OrderMapper {

    @Autowired
    protected DataSource dataSource;

    public abstract OrderResponseDTO orderDTOToOrderResponseDTO(OrderDTO orderDTO);

    public abstract List<OrderResponseDTO> orderDTOsToOrderResponseDTOs(List<OrderDTO> orders);

    @Mapping(target = "client", expression = "java(orderCheckoutRequestDTO.clientId() == null ? null : dataSource.findByIdClient(orderCheckoutRequestDTO.clientId()))")
    @Mapping(target = "items", source = "orderItems")
    public abstract OrderDTO orderCheckoutRequestDTOToOrderDTO(OrderCheckoutRequestDTO orderCheckoutRequestDTO);

    @Mapping(target = "product", expression = "java(orderItemCheckoutRequestDTO.productId() == null ? null : dataSource.findByIdProduct(orderItemCheckoutRequestDTO.productId()))")
    @Mapping(target = "unitPrice", expression = "java(orderItemCheckoutRequestDTO.productId() == null ? null : dataSource.findByIdProduct(orderItemCheckoutRequestDTO.productId()).price())")
    public abstract OrderItemDTO orderItemCheckoutRequestDTOToOrderItemDTO(OrderItemCheckoutRequestDTO orderItemCheckoutRequestDTO);

}