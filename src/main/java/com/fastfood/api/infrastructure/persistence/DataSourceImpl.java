package com.fastfood.api.infrastructure.persistence;

import com.fastfood.api.commons.dtos.client.ClientDTO;
import com.fastfood.api.commons.dtos.image.ImageDTO;
import com.fastfood.api.commons.dtos.order.OrderDTO;
import com.fastfood.api.commons.dtos.order.OrderFilter;
import com.fastfood.api.commons.dtos.payment.PaymentDTO;
import com.fastfood.api.entities.*;
import com.fastfood.api.entities.enums.PaymentStatus;
import com.fastfood.api.infrastructure.mappers.*;
import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.commons.dtos.product.ProductFilter;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.infrastructure.persistence.entities.*;
import com.fastfood.api.infrastructure.specification.OrderSpecification;
import com.fastfood.api.infrastructure.specification.ProductSpecification;
import com.fastfood.api.commons.exceptions.NotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSourceImpl implements DataSource {

    @Autowired
    private ProductSpecification productSpecification;
    @Autowired
    private SpringProductRepository springProductRepository;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private SpringClientRepository springClientRepository;
    @Autowired
    private ClientMapper clientMapper;
    @Autowired
    private SpringOrderRepository springOrderRepository;
    @Autowired
    private OrderEntityMapper orderMapperEntity;
    @Autowired
    private OrderSpecification orderSpecification;
    @Autowired
    private ImageMapper imageMapper;
    @Autowired
    private SpringImageRepository springImageRepository;
    @Autowired
    private SpringPaymentRepository springPaymentRepository;
    @Autowired
    private PaymentMapper paymentMapper;

    @Override
    public ProductDTO createProduct(ProductDTO product) {

        ProductEntity productEntityToSave = productMapper.productDTOToProductEntity(product);
        ProductEntity productEntitySaved = this.springProductRepository.save(productEntityToSave);
        return productMapper.productEntityToProductDTO(productEntitySaved);
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO product) {

        ProductEntity productEntityToUpdate = productMapper.productDTOToProductEntity(product);
        ProductEntity productEntity = this.springProductRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found: Id " + id));

        BeanUtils.copyProperties(productEntityToUpdate, productEntity, "id", "active", "createdAt", "updatedAt");
        ProductEntity productEntityUpdated = this.springProductRepository.save(productEntity);

        return productMapper.productEntityToProductDTO(productEntityUpdated);
    }

    @Override
    public void deleteProduct(Long id) {

        ProductEntity productEntity = this.springProductRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found: Id " + id));
        productEntity.setActive(Boolean.FALSE);
        this.springProductRepository.save(productEntity);
    }

    @Override
    public Page<ProductDTO> findAllByFilterProduct(ProductFilter filter, Pageable pageable) {

        Page<ProductEntity> productsEntityPage = this.springProductRepository.findAll(productSpecification.getFilter(filter), pageable);
        List<ProductDTO> list = productMapper.productsEntityToProductDTOs(productsEntityPage.getContent());

        return new PageImpl<>(list, pageable, productsEntityPage.getTotalElements());
    }

    @Override
    public List<ProductDTO> findAllByIdInProduct(List<Long> ids) {

        List<ProductEntity> productEntities = this.springProductRepository.findAllByIdIn(ids);
        return productMapper.productsEntityToProductDTOs(productEntities);
    }

    @Override
    public ProductDTO findByIdProduct(Long id) {

        ProductEntity productEntity = this.springProductRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found: Id " + id));
        return productMapper.productEntityToProductDTO(productEntity);
    }

    @Override
    public ClientDTO createClient(ClientDTO client) {
        ClientEntity clientEntity = this.springClientRepository.save(this.clientMapper.clientDTOToClientEntity(client));
        return this.clientMapper.clientEntityToClientDTO(clientEntity);
    }

    @Override
    public Boolean existsClientByEmailOrByCpf(String email, String cpf) {
        return this.springClientRepository.existsByEmailOrCpf(email, cpf);
    }

    @Override
    public ClientDTO findByCpfClient(String cpf) {
        ClientEntity clientEntity = this.springClientRepository.findByCpf(cpf).orElse(null);
        return clientMapper.clientEntityToClientDTO(clientEntity);
    }

    @Override
    public ClientDTO findByIdClient(Long id) {

        ClientEntity clientEntity = this.springClientRepository.findById(id).orElseThrow(() -> new NotFoundException("Client not found: Id " + id));
        return clientMapper.clientEntityToClientDTO(clientEntity);
    }

    @Override
    public Order createOrder(OrderDTO order) {
        OrderEntity orderEntityToSave = orderMapperEntity.orderDTOToOrderEntity(order);
        orderEntityToSave.getItems().forEach(orderItemEntity -> orderItemEntity.setOrder(orderEntityToSave));
        orderEntityToSave.getPayment().setOrder(orderEntityToSave);
        OrderEntity orderEntitySaved = this.springOrderRepository.save(orderEntityToSave);
        return this.orderMapperEntity.orderEntityToOrder(orderEntitySaved);
    }

    @Override
    public void saveOrder(Order order) {
        OrderEntity orderEntityToSave = orderMapperEntity.orderToOrderEntity(order);
        this.springOrderRepository.save(orderEntityToSave);
    }

    @Override
    public Page<Order> findAllOrderByFilter(OrderFilter filter, Pageable pageable) {
        Page<OrderEntity> ordersEntityPage = this.springOrderRepository.findAll(orderSpecification.getFilter(filter), pageable);
        List<Order> list = orderMapperEntity.orderEntitiesToOrders(ordersEntityPage.getContent());

        return new PageImpl<>(list, pageable, ordersEntityPage.getTotalElements());
    }


    @Override
    public ImageDTO saveImage(ImageDTO imageDTO) {

        ImageEntity imageEntity = imageMapper.imageDTOToImageEntity(imageDTO);
        ImageEntity imageEntitySaved = this.springImageRepository.save(imageEntity);
        return imageMapper.imageEntityToImageDTO(imageEntitySaved);
    }

    @Override
    public ImageDTO findImageById(Long idImage) {

        ImageEntity imageEntity = this.springImageRepository.findById(idImage).orElseThrow(() -> new NotFoundException("Imagem not found: Id " + idImage));
        return imageMapper.imageEntityToImageDTO(imageEntity);
    }

    @Override
    public Page<ImageDTO> listImagesByProduct(ProductDTO productDTO, Pageable pageable) {

        ProductEntity productEntity = productMapper.productDTOToProductEntity(productDTO);
        Page<ImageEntity> imagesEntityPage = this.springImageRepository.findAllByProduct(productEntity, pageable);
        List<ImageDTO> list = imageMapper.imageEntitiesToImageDTOs(imagesEntityPage.getContent());

        return new PageImpl<>(list, pageable, imagesEntityPage.getTotalElements());
    }

    @Override
    public void deleteImage(ImageDTO imageDTO) {

        ImageEntity imageEntity = imageMapper.imageDTOToImageEntity(imageDTO);
        springImageRepository.delete(imageEntity);
    }

    @Override
    public PaymentDTO updatePayment(PaymentDTO paymentDTO) {
        PaymentEntity paymentEntityToUpdate = paymentMapper.paymentDTOToPaymentEntity(paymentDTO);
        PaymentEntity paymentntityUpdated = this.springPaymentRepository.save(paymentEntityToUpdate);
        return  paymentMapper.paymentEntityToPaymentDTO(paymentntityUpdated);
    }

    @Override
    public PaymentStatus getStatusByOrderId(Long orderId) {
        PaymentEntity entity = this.springPaymentRepository.findByOrderId(orderId);
        return entity.getStatus();
    }

    @Override
    public Order findOrderById(Long id) {
        OrderEntity orderEntity = this.springOrderRepository.findById(id).orElse(null);
        return orderMapperEntity.orderEntityToOrder(orderEntity);
    }


}
