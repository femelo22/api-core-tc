package com.fastfood.api.infrastructure.service;


import com.fastfood.api.commons.dtos.mercadopago.MercadoPagoItemDTO;
import com.fastfood.api.commons.dtos.mercadopago.MercadoPagoRequestDTO;
import com.fastfood.api.commons.dtos.mercadopago.MercadoPagoResponseDTO;
import com.fastfood.api.commons.dtos.order.OrderDTO;
import com.fastfood.api.commons.dtos.order.OrderItemDTO;
import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.OrderItem;
import com.fastfood.api.entities.Product;
import com.fastfood.api.commons.interfaces.service.MercadoPagoServicePort;
import com.fastfood.api.commons.interfaces.service.ProductServicePort;
import com.fastfood.api.commons.exceptions.IntegracaoMercadoPagoException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MercadoPagoService implements MercadoPagoServicePort {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private  RestTemplate restTemplate;

    @Value("${mercadopago.api.url}")
    private String mercadoPagoUrl;

    @Value("${mercadopago.token}")
    private String mercadoPagoToken;

    @Value("${mercadopago.notification-url}")
    private String notificationUrl;

    @Value("${mercadopago.collector-id}")
    private String collectorId;

    @Value("${mercadopago.pos-id}")
    private String posId;

    private String unit_measure = "unit";


    public String gerarQrCode(OrderDTO orderDTO) {
        try {
            List<MercadoPagoItemDTO> itens = mapOrderItems(orderDTO.items());
            MercadoPagoRequestDTO mpRequest = new MercadoPagoRequestDTO();
            //verificar como faremos, pois ID é criado apenas após persistir no banco
            mpRequest.setExternal_reference(orderDTO.id().toString());
            mpRequest.setNotification_url(notificationUrl);
            mpRequest.setTotal_amount(orderDTO.totalPrice());
            mpRequest.setItems(itens);
            mpRequest.setTitle("Pedido lanchonete");
            mpRequest.setDescription("Pedido lanchonete");

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(mercadoPagoToken);

            HttpEntity<MercadoPagoRequestDTO> entity = new HttpEntity<>(mpRequest, headers);

            ResponseEntity<MercadoPagoResponseDTO> response = restTemplate.postForEntity(
                    mercadoPagoUrl,
                    entity,
                    MercadoPagoResponseDTO.class,
                    collectorId,
                    posId
            );

            return response.getBody().getQr_data();

        } catch (Exception e) {
            throw new IntegracaoMercadoPagoException("Erro ao gerar QR Code com Mercado Pago: " + e.getMessage(), e);
        }
    }

    private List<MercadoPagoItemDTO> mapOrderItems(List<OrderItemDTO> orderItems) {
        return orderItems.stream()
                .map(orderItem -> {
                    ProductDTO product = dataSource.findByIdProduct(orderItem.product().id());
                    return new MercadoPagoItemDTO(
                            product.id().toString(),
                            product.category().toString(),
                            product.name(),
                            product.description(),
                            orderItem.amount(),
                            unit_measure,
                            product.price(),
                            product.price().multiply(BigDecimal.valueOf(orderItem.amount()))
                    );
                })
                .collect(Collectors.toList());
    }
}