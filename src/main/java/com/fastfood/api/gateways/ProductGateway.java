package com.fastfood.api.gateways;

import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Product;
import com.fastfood.api.commons.dtos.product.ProductFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public class ProductGateway {

    //mudar para datasource
    private DataSource dataSource;


    private  ProductGateway(DataSource dataSource)
    {
        this.dataSource = dataSource;
    }

    public static ProductGateway build(DataSource dataSource){
        return new ProductGateway(dataSource);
    }

    //o gateway é como um mapper, então recebe entity e retorna entity e dentro dele ele faz o mapper
    public Product create(Product product){
        ProductDTO result = dataSource.createProduct(
                new ProductDTO(
                        product.getId(),
                        product.getCategory(),
                        product.getName(),
                        product.getPrice(),
                        product.getDescription(),
                        product.getActive(),
                        product.getCreatedAt(),
                        product.getUpdatedAt()));
        return result.toEntity();
    }

    public Product update(Long id, Product product){
        ProductDTO result = dataSource.updateProduct(id,   new ProductDTO(
                product.getId(),
                product.getCategory(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                product.getActive(),
                product.getCreatedAt(),
                product.getUpdatedAt()));;
        return result.toEntity();
    }

    public void deleteImage(Long id){
        this.dataSource.deleteProduct(id);
    }

    public Product findById(Long id){
        ProductDTO result = this.dataSource.findByIdProduct(id);
        return result.toEntity();
    }

    public Page<Product> findAllByFilter(ProductFilter filter, Pageable pageable) {
        Page<ProductDTO> products = dataSource.findAllByFilterProduct(filter, pageable);
        return products.map(product -> product.toEntity());
    }


}
