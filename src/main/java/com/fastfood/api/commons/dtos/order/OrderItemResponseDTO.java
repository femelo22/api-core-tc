package com.fastfood.api.commons.dtos.order;

import com.fastfood.api.commons.dtos.product.ProductResponseDTO;

import java.math.BigDecimal;

public record OrderItemResponseDTO(
        Long id,
        ProductResponseDTO product,
        Integer amount,
        BigDecimal unitPrice,
        String notes) {
}
