package com.fastfood.api.commons.dtos.payment;

import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.Payment;
import com.fastfood.api.entities.Product;
import com.fastfood.api.entities.enums.PaymentStatus;
import com.fastfood.api.entities.enums.PaymentType;

public record PaymentDTO ( Long id,
         Order order,
         PaymentType type,
         PaymentStatus status,
         String qrCode){
    public Payment toEntity(){
        return new Payment(id, order, type, status, qrCode);
    }

    public static PaymentDTO fromPayment(Payment payment){
        return new PaymentDTO(payment.getId(),payment.getOrder(),payment.getType(),payment.getStatus(),payment.getQrCode() );
    }

    public void qrCode(String qrCode) {
        this.qrCode(qrCode);
    }

    public PaymentDTO withQrCode(String newQrCode) {
        return new PaymentDTO(this.id(), this.order(), this.type(), this.status(), newQrCode);
    }

    public PaymentDTO withStatus(PaymentStatus newStatus) {
        return new PaymentDTO(this.id(), this.order(), this.type(), newStatus, this.qrCode());
    }
}
