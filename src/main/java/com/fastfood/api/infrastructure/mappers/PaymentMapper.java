package com.fastfood.api.infrastructure.mappers;

import com.fastfood.api.commons.dtos.payment.PaymentDTO;
import com.fastfood.api.entities.Payment;
import com.fastfood.api.infrastructure.persistence.entities.PaymentEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    PaymentEntity paymentToPaymentEntity(Payment payment);
    Payment paymentEntityToPayment(PaymentEntity paymentEntity);

    PaymentEntity paymentDTOToPaymentEntity(PaymentDTO paymentDTO);

    PaymentDTO paymentEntityToPaymentDTO(PaymentEntity paymentntityUpdated);
}
