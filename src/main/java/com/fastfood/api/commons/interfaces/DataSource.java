package com.fastfood.api.commons.interfaces;

import com.fastfood.api.commons.dtos.client.ClientDTO;
import com.fastfood.api.commons.dtos.image.ImageDTO;
import com.fastfood.api.commons.dtos.order.OrderDTO;
import com.fastfood.api.commons.dtos.order.OrderFilter;
import com.fastfood.api.commons.dtos.payment.PaymentDTO;
import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.commons.dtos.product.ProductFilter;
import com.fastfood.api.entities.Client;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.Payment;
import com.fastfood.api.entities.enums.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.jaxb.SpringDataJaxb;

import java.util.List;

public interface DataSource {
    ProductDTO createProduct(ProductDTO product);

    ProductDTO updateProduct(Long id, ProductDTO product);

    void deleteProduct(Long id);

    Page<ProductDTO> findAllByFilterProduct(ProductFilter filter, Pageable pageable);

    List<ProductDTO> findAllByIdInProduct(List<Long> ids);

    ProductDTO findByIdProduct(Long id);

    ClientDTO createClient(ClientDTO client);

    Boolean existsClientByEmailOrByCpf(String email, String cpf);

    ClientDTO findByCpfClient(String cpf);

    ClientDTO findByIdClient(Long id);

    Order createOrder(OrderDTO order);

    void saveOrder(Order order);

    Page<Order> findAllOrderByFilter(OrderFilter filter, Pageable pageable);

    ImageDTO saveImage(ImageDTO image);

    ImageDTO findImageById(Long idImage);

    Page<ImageDTO> listImagesByProduct(ProductDTO product, Pageable pageable);

    void deleteImage(ImageDTO imageDTO);

    PaymentDTO updatePayment(PaymentDTO paymentDTO);

    PaymentStatus getStatusByOrderId(Long id);

    Order findOrderById(Long id);
}
