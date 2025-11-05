package com.fastfood.api.usecase.client;

import com.fastfood.api.commons.exceptions.NotFoundException;
import com.fastfood.api.entities.Client;
import com.fastfood.api.gateways.ClientGateway;

public class FindByCpfClientUseCase {
    private final ClientGateway clientGateway;

    public FindByCpfClientUseCase(ClientGateway clientGateway) {
        this.clientGateway = clientGateway;
    }

    public static FindByCpfClientUseCase build(ClientGateway clientGateway){
        return new FindByCpfClientUseCase(clientGateway);
    }

    public Client run(String cpf){
        Client client = clientGateway.findByCpf(cpf);
        if(client == null){
            throw new NotFoundException("Client not found");
        }
        return client;
    }
}
