package com.fastfood.api.gateways;

import com.fastfood.api.commons.dtos.payment.PaymentDTO;
import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Payment;
import com.fastfood.api.entities.Product;

public class PaymentGateway {
    private DataSource dataSource;


    private  PaymentGateway(DataSource dataSource)
    {
        this.dataSource = dataSource;
    }

    public static PaymentGateway build(DataSource dataSource){
        return new PaymentGateway(dataSource);
    }

    public Payment update(Payment payment){
        PaymentDTO result = dataSource.updatePayment(  new PaymentDTO(
                payment.getId(),
                payment.getOrder(),
                payment.getType(),
                payment.getStatus(),
                payment.getQrCode()));;
        return result.toEntity();
    }
}
