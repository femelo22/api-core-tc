package com.fastfood.api.controllers;

import com.fastfood.api.commons.dtos.payment.PaymentDTO;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Payment;
import com.fastfood.api.gateways.PaymentGateway;
import com.fastfood.api.usecase.payment.UpdatePaymentUseCase;

public class PaymentController {

    private final UpdatePaymentUseCase updatePaymentUseCase;

    public PaymentController (DataSource dataSource){
        PaymentGateway paymentGateway =  PaymentGateway.build(dataSource);
        this.updatePaymentUseCase = UpdatePaymentUseCase.build(paymentGateway);
    }

    public static PaymentController build(DataSource dataSource) {
        return new PaymentController(dataSource);
    }


    public PaymentDTO updatePayment(PaymentDTO paymentDTO){
        Payment paymentReturn =  updatePaymentUseCase.run(new Payment(paymentDTO.id(),paymentDTO.order(), paymentDTO.type(),paymentDTO.status(), paymentDTO.qrCode()));
        return PaymentDTO.fromPayment(paymentReturn);
    }

}
