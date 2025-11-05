package com.fastfood.api.controllers;

import com.fastfood.api.commons.dtos.client.ClientRequestDTO;
import com.fastfood.api.commons.dtos.client.ClientResponseDTO;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Client;
import com.fastfood.api.gateways.ClientGateway;
import com.fastfood.api.presenters.ClientPresenter;
import com.fastfood.api.usecase.client.FindByCpfClientUseCase;
import com.fastfood.api.usecase.client.CreateClientUseCase;

public class ClientController {
    private final CreateClientUseCase createClientUseCase;
    private final FindByCpfClientUseCase findByCpfClientUseCase;

    public ClientController(DataSource dataSource) {
        ClientGateway clientGateway = ClientGateway.build(dataSource);
        this.createClientUseCase = CreateClientUseCase.build(clientGateway);
        this.findByCpfClientUseCase = FindByCpfClientUseCase.build(clientGateway);
    }

    public ClientResponseDTO create(ClientRequestDTO clientRequestDTO) {
        Client newClient = this.createClientUseCase.run(new Client(
                clientRequestDTO.name(),
                clientRequestDTO.cpf(),
                clientRequestDTO.email(),
                clientRequestDTO.phone()));
        return ClientPresenter.toResponseDTO(newClient);
    }

    public ClientResponseDTO findByCpf(String cpf) {
        Client client = this.findByCpfClientUseCase.run(cpf);
        return ClientPresenter.toResponseDTO(client);
    }

}
