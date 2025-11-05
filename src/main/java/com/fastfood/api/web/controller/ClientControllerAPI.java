package com.fastfood.api.web.controller;

import com.fastfood.api.commons.dtos.client.ClientRequestDTO;
import com.fastfood.api.commons.dtos.client.ClientResponseDTO;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.controllers.ClientController;
import com.fastfood.api.entities.Client;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Tag(name = "Client", description = "Operations about client")
@RestController
@RequestMapping("api/clients")
public class ClientControllerAPI {

    private final ClientController clientController;

    public ClientControllerAPI(DataSource datasource) {
        this.clientController = new ClientController(datasource);
    }

    @Operation(summary = "Creates a client", description = "Create a client.")
    @ApiResponse(responseCode = "201", description = "Created", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Client.class)))
    @PostMapping
    public ResponseEntity<ClientResponseDTO> create(@Valid @RequestBody ClientRequestDTO clientRequestDTO, UriComponentsBuilder uriComponentsBuilder) {

        ClientResponseDTO client = clientController.create(clientRequestDTO);
        URI location = uriComponentsBuilder.path("/api/clients/{id}").buildAndExpand(client.id()).toUri();
        return ResponseEntity.created(location).body(client);
    }

    @Operation(summary = "Returns a client", description = "Return a client by cpf.")
    @ApiResponse(responseCode = "200", description = "Ok", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Client.class)))
    @GetMapping
    public ResponseEntity<ClientResponseDTO> getByCpf(@RequestParam String cpf) {

        ClientResponseDTO client = clientController.findByCpf(cpf);
        return ResponseEntity.ok().body(client);
    }
}

