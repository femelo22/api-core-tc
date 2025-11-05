package com.fastfood.api.web.controller;

import com.fastfood.api.commons.dtos.order.*;
import com.fastfood.api.commons.dtos.payment.PaymentDTO;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.controllers.OrderController;
import com.fastfood.api.controllers.PaymentController;
import com.fastfood.api.infrastructure.mappers.OrderMapper;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.Payment;
import com.fastfood.api.entities.enums.OrderStatus;
import com.fastfood.api.entities.enums.PaymentStatus;
import com.fastfood.api.commons.interfaces.service.MercadoPagoServicePort;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Order", description = "Operations about order")
@RestController
@RequestMapping("api/orders")
public class OrderControllerAPI {

    private final OrderController orderController;

    private final PaymentController paymentController;

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private MercadoPagoServicePort mercadoPagoService;


    public OrderControllerAPI(DataSource dataSource) {

        this.orderController = OrderController.build(dataSource);
        this.paymentController = PaymentController.build(dataSource);
    }

    @Operation(summary = "Creates and Checkout an order", description = "Creates and Checkout an order.")
    @ApiResponse(responseCode = "200", description = "Ok", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Order.class)))
    @PostMapping("/checkout")
    @Transactional
    public ResponseEntity<OrderCheckoutResponseDTO> checkout(@Valid @RequestBody OrderCheckoutRequestDTO orderCheckoutRequestDTO) {

        // Cria DTO inicial a partir da requisição
        OrderDTO orderToCreate = orderMapper.orderCheckoutRequestDTOToOrderDTO(orderCheckoutRequestDTO);
        PaymentDTO payment = new PaymentDTO(null, null, orderCheckoutRequestDTO.paymentType(), PaymentStatus.CREATED, null);
        // Substitui o pagamento no DTO do pedido
        orderToCreate = orderToCreate.withPayment(payment);
        OrderDTO orderCreatedDTO = this.orderController.createCheckoutOrder(orderToCreate);
        String qrCode = mercadoPagoService.gerarQrCode(orderCreatedDTO);
        // Atualiza o DTO de pagamento com o QR Code
        PaymentDTO updatedPaymentWithQr = orderCreatedDTO.payment().withQrCode(qrCode);
        PaymentDTO paymentUpdated = paymentController.updatePayment(updatedPaymentWithQr);

        orderCreatedDTO = orderCreatedDTO.withPayment(paymentUpdated);

        return ResponseEntity.ok().body(
                new OrderCheckoutResponseDTO(
                        "Pedido enviado para fila de processamento.",
                        orderMapper.orderDTOToOrderResponseDTO(orderCreatedDTO)
                )
        );  }

    @Operation(summary = "Returns orders by filter", description = "Return orders by filter.")
    @ApiResponse(responseCode = "200", description = "Ok", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Page.class)))
    @GetMapping
    public ResponseEntity<Page<OrderResponseDTO>> findAllByFilter(@ModelAttribute OrderFilter filter,
                                                                  @PageableDefault(page = 0, size = 10)
                                                                  @SortDefault.SortDefaults({
                                                                          @SortDefault(
                                                                                  sort = "status",
                                                                                  direction = Sort.Direction.DESC),
                                                                          @SortDefault(
                                                                                  sort = "date",
                                                                                  direction = Sort.Direction.ASC)
                                                                  }) Pageable pageable) {
        filter.setStatusNotEquals(OrderStatus.FINISHED);
        Page<OrderDTO> page = this.orderController.findAllByFilter(filter, pageable);
        List<OrderResponseDTO> list = orderMapper.orderDTOsToOrderResponseDTOs(page.getContent());
        return ResponseEntity.ok().body(new PageImpl<>(list, pageable, page.getTotalElements()));
    }


    @Operation(summary = "Change order Status according to nextStatus parameter", description = "Validate next status and change status")
    @PatchMapping("/{orderId}")
    public ResponseEntity<?> changeOrderStatus(@PathVariable Long orderId,
                                               @RequestParam OrderStatus nextStatus) {
        this.orderController.changeStatus(orderId, nextStatus);
        return ResponseEntity.ok().build();
    }
}
