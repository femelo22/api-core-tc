package com.fastfood.api.commons.dtos.order;

public record OrderCheckoutResponseDTO(
        String message,
        OrderResponseDTO order) {

}
