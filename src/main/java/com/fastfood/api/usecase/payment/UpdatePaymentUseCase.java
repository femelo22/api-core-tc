package com.fastfood.api.usecase.payment;

import com.fastfood.api.commons.exceptions.NotFoundException;
import com.fastfood.api.entities.Payment;
import com.fastfood.api.entities.Product;
import com.fastfood.api.gateways.PaymentGateway;
import com.fastfood.api.gateways.ProductGateway;
import com.fastfood.api.usecase.product.UpdateProductUseCase;

public class UpdatePaymentUseCase {
    private PaymentGateway paymentGateway;

    public  UpdatePaymentUseCase(PaymentGateway paymentGateway)
    {
        this.paymentGateway = paymentGateway;
    }

    public static UpdatePaymentUseCase build(PaymentGateway paymentGateway){
        return new UpdatePaymentUseCase(paymentGateway);
    }

    public Payment run(Payment payment) {
        return paymentGateway.update(payment);
    }
}
