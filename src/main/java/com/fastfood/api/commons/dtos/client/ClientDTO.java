package com.fastfood.api.commons.dtos.client;

import com.fastfood.api.entities.Client;

import java.time.LocalDateTime;

public record ClientDTO(
        Long id,
        String name,
        String cpf,
        String email,
        String phone,
        LocalDateTime createdAt,
        LocalDateTime updatedAt){
    public Client toEntity(){
        return new Client(this.id, this.name, this.cpf, this.email, this.phone, this.createdAt, this.updatedAt);
    }
    public static ClientDTO fromClient(Client client){
        return new ClientDTO(client.getId(), client.getName(), client.getCpf(), client.getEmail(), client.getPhone(), client.getCreatedAt(), client.getUpdatedAt());
    }
}
