package com.fastfood.api.commons.dtos.client;

public record ClientFilter(
        Long id,
        String name,
        String cpf,
        String email,
        String phone) {
}
