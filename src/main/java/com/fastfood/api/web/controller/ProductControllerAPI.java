package com.fastfood.api.web.controller;

import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.controllers.ProductController;
import com.fastfood.api.commons.dtos.product.ProductFilter;
import com.fastfood.api.commons.dtos.product.ProductRequestDTO;
import com.fastfood.api.commons.dtos.product.ProductResponseDTO;
import com.fastfood.api.entities.Product;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Tag(name = "Product", description = "Operations about product")
@RestController
@RequestMapping("api/products")
public class ProductControllerAPI {


    private final ProductController productController;

    public ProductControllerAPI(DataSource dataSource) {
        this.productController = new ProductController(dataSource);
    }

    @Operation(summary = "Creates a product", description = "Create a product.")
    @ApiResponse(responseCode = "201", description = "Created", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Product.class)))
    @PostMapping
    public ResponseEntity<ProductResponseDTO> create(@Valid @RequestBody ProductRequestDTO productRequestDTO,
                                                     UriComponentsBuilder uriComponentsBuilder) {

        ProductResponseDTO responseDTO = productController.create(productRequestDTO);
        URI location = uriComponentsBuilder.path("/api/products/{id}").buildAndExpand(responseDTO.id()).toUri();
        return ResponseEntity.created(location).body(responseDTO);
    }

    @Operation(summary = "Update a product", description = "Update an existing product by Id.")
    @ApiResponse(responseCode = "202", description = "Updated", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Product.class)))
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> update(@PathVariable Long id,
                                                     @Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductResponseDTO responseDTO = productController.update(id, requestDTO);
        return ResponseEntity.accepted().body(responseDTO);
    }

    @Operation(summary = "Deletes a product", description = "Delete an existing product by Id.")
    @ApiResponse(responseCode = "204", description = "No Content")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productController.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Returns products by filter", description = "Return products by filter.")
    @ApiResponse(responseCode = "200", description = "Ok", content = @Content(mediaType = "application/json"))
    @GetMapping
    public ResponseEntity<Page<ProductResponseDTO>> findAllByFilter(@ModelAttribute ProductFilter filter,
                                                                    @PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(productController.findAllByFilter(filter, pageable));
    }
}