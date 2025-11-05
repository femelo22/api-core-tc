package com.fastfood.api.gateways;

import com.fastfood.api.commons.dtos.client.ClientDTO;
import com.fastfood.api.commons.exceptions.UniqueViolationException;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Client;

public class ClientGateway {
    private DataSource dataSource;

    private ClientGateway(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public static ClientGateway build(DataSource dataSource) {
        return new ClientGateway(dataSource);
    }

    public Client create(Client client) {
        ClientDTO clientDTO = this.dataSource.createClient(
                new ClientDTO(
                        client.getId(),
                        client.getName(),
                        client.getCpf(),
                        client.getEmail(),
                        client.getPhone(),
                        client.getCreatedAt(),
                        client.getUpdatedAt()));
        return clientDTO.toEntity();
    }

    public Boolean existsByEmailOrByCpf(String email, String cpf) {
        return this.dataSource.existsClientByEmailOrByCpf(email, cpf);
    }

    public Client findByCpf(String cpf) {
        return this.dataSource.findByCpfClient(cpf).toEntity();
    }
}
