    package com.fastfood.api.controllers;

    import com.fastfood.api.commons.interfaces.DataSource;
    import com.fastfood.api.entities.Product;
    import com.fastfood.api.usecase.product.CreateProductUseCase;
    import com.fastfood.api.usecase.product.DeleteProductUseCase;
    import com.fastfood.api.usecase.product.FindAllByFilterProductUseCase;
    import com.fastfood.api.usecase.product.UpdateProductUseCase;
    import com.fastfood.api.gateways.ProductGateway;
    import com.fastfood.api.commons.dtos.product.ProductFilter;
    import com.fastfood.api.commons.dtos.product.ProductRequestDTO;
    import com.fastfood.api.commons.dtos.product.ProductResponseDTO;
    import com.fastfood.api.presenters.ProductPresenter;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.PageImpl;
    import org.springframework.data.domain.Pageable;


    import java.util.List;

    public class ProductController {

        private final CreateProductUseCase createProductUseCase;
        private final UpdateProductUseCase updateProductUseCase;
        private final DeleteProductUseCase deleteProductUseCase;
        private final FindAllByFilterProductUseCase findAllByFilterProductUseCase;

        public ProductController(DataSource dataSource) {
            ProductGateway productGateway = ProductGateway.build(dataSource);
            this.createProductUseCase = CreateProductUseCase.build(productGateway);
            this.updateProductUseCase = UpdateProductUseCase.build(productGateway);
            this.deleteProductUseCase = DeleteProductUseCase.build(productGateway);
            this.findAllByFilterProductUseCase = FindAllByFilterProductUseCase.build(productGateway);
        }

        public ProductResponseDTO create(ProductRequestDTO requestDTO) {
            Product product = createProductUseCase.run(new Product(requestDTO.category(),requestDTO.name(), requestDTO.price(), requestDTO.description()));
            return ProductPresenter.toProductResponseDTO(product);
        }

        public ProductResponseDTO update(Long id, ProductRequestDTO requestDTO) {
            Product product = updateProductUseCase.run(id, new Product(requestDTO.category(),requestDTO.name(), requestDTO.price(), requestDTO.description()));
            return ProductPresenter.toProductResponseDTO(product);
        }

        public void delete(Long id) {
            deleteProductUseCase.run(id);
        }


        public Page<ProductResponseDTO> findAllByFilter(ProductFilter filter, Pageable pageable) {
            Page<Product> page = findAllByFilterProductUseCase.run(filter, pageable);
            List<ProductResponseDTO> dtoList = ProductPresenter.toProductResponseDtoList(page.getContent());
            return new PageImpl<>(dtoList, pageable, page.getTotalElements());
        }
    }
