package com.fastfood.api.presenters;

import com.fastfood.api.commons.dtos.client.ClientResponseDTO;
import com.fastfood.api.entities.Client;

public class ClientPresenter {
    public static ClientResponseDTO toResponseDTO(Client client){
        return new ClientResponseDTO(
                client.getId(),
                client.getName(),
                client.getCpf(),
                client.getEmail(),
                client.getPhone(),
                client.getCreatedAt(),
                client.getUpdatedAt());
    }
}
