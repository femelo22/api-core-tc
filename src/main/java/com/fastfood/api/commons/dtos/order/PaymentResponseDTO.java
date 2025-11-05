package com.fastfood.api.commons.dtos.order;

import com.fastfood.api.entities.enums.PaymentStatus;
import com.fastfood.api.entities.enums.PaymentType;

public record PaymentResponseDTO(
        Long id,
        PaymentType type,
        PaymentStatus status,
        String qrCode) {
}
