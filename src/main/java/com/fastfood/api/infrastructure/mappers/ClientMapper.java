package com.fastfood.api.infrastructure.mappers;

import com.fastfood.api.commons.dtos.client.ClientDTO;
import com.fastfood.api.infrastructure.persistence.entities.ClientEntity;
import com.fastfood.api.commons.dtos.client.ClientRequestDTO;
import com.fastfood.api.commons.dtos.client.ClientResponseDTO;
import com.fastfood.api.entities.Client;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientEntity clientToClientEntity(Client client);

    Client clientEntityToClient(ClientEntity clientEntity);

    ClientEntity clientDTOToClientEntity(ClientDTO clientDTO);

    ClientDTO clientEntityToClientDTO(ClientEntity client);
}