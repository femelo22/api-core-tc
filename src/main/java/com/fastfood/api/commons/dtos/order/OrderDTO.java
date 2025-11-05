package com.fastfood.api.commons.dtos.order;

import com.fastfood.api.commons.dtos.client.ClientDTO;
import com.fastfood.api.commons.dtos.payment.PaymentDTO;
import com.fastfood.api.entities.*;
import com.fastfood.api.entities.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderDTO(
        Long id,
        ClientDTO client,
        String cpf,
        OrderStatus status,
        BigDecimal totalPrice,
        LocalDateTime date,
        PaymentDTO payment,
        List<OrderItemDTO> items) {

    public OrderDTO withPayment(PaymentDTO newPayment) {
        return new OrderDTO(
                this.id(),
                this.client(),
                this.cpf(),
                this.status(),
                this.totalPrice(),
                this.date(),
                newPayment,
                this.items()
        );
    }

    public Order toOrder() {
        return new Order(
                this.id(),
                this.client().toEntity(),
                this.cpf(),
                this.status(),
                this.totalPrice(),
                this.date(),
                this.payment().toEntity(),
                this.items().stream().map(
                        OrderItemDTO::toItem).toList());
    }

    public static OrderDTO fromOrder(Order order) {
        return new OrderDTO(
                order.getId(),
                new ClientDTO(order.getClient().getId(),order.getClient().getName(),order.getClient().getCpf(),order.getClient().getEmail(),order.getClient().getPhone(),order.getClient().getCreatedAt(),order.getClient().getUpdatedAt()),
                order.getCpf(),
                order.getStatus(),
                order.getTotalPrice(),
                order.getDate(),
                new PaymentDTO(order.getPayment().getId(),order.getPayment().getOrder(),order.getPayment().getType(),order.getPayment().getStatus(),order.getPayment().getQrCode()),
                order.getItems().stream().map(item -> OrderItemDTO.fromItem(item)).toList());
    }



}

