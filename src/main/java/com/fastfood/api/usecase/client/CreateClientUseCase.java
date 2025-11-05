package com.fastfood.api.usecase.client;

import com.fastfood.api.commons.exceptions.UniqueViolationException;
import com.fastfood.api.entities.Client;
import com.fastfood.api.gateways.ClientGateway;

public class CreateClientUseCase {

    private final ClientGateway clientGateway;

    public CreateClientUseCase(ClientGateway clientGateway) {
        this.clientGateway = clientGateway;
    }

    public static CreateClientUseCase build(ClientGateway clientGateway) {
        return new CreateClientUseCase(clientGateway);
    }

    public Client run(Client client) {
        if(this.clientGateway.existsByEmailOrByCpf(client.getEmail(), client.getCpf())) {
            throw new UniqueViolationException("User already created");
        }
        return this.clientGateway.create(client);
    }
}
