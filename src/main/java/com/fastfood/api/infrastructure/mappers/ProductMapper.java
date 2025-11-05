package com.fastfood.api.infrastructure.mappers;

import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.commons.dtos.product.ProductRequestDTO;
import com.fastfood.api.commons.dtos.product.ProductResponseDTO;
import com.fastfood.api.entities.Product;
import com.fastfood.api.infrastructure.persistence.entities.ProductEntity;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product productRequestDTOToProduct(ProductRequestDTO productRequestDTO);

    ProductResponseDTO productToProductResponseDTO(Product product);

    List<ProductResponseDTO> productsToProductResponseDTOs(List<Product> products);

    ProductEntity productToProductEntity(Product product);

    Product productEntityToProduct(ProductEntity productEntity);

    List<Product> productEntitiesToProducts(List<ProductEntity> productEntities);

    ProductDTO productEntityToProductDTO(ProductEntity productEntity);

    ProductEntity productDTOToProductEntity(ProductDTO productDTO);

    List<ProductDTO> productsEntityToProductDTOs(List<ProductEntity> productEntities);

}