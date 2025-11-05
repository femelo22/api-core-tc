package com.fastfood.api.commons.interfaces.service;

import com.fastfood.api.commons.dtos.order.OrderDTO;
import com.fastfood.api.entities.Order;

public interface MercadoPagoServicePort {
    String gerarQrCode(OrderDTO orderDTO);
}
