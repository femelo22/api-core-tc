package com.fastfood.api.commons.dtos.order;

import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.entities.Order;
import com.fastfood.api.entities.OrderItem;
import com.fastfood.api.entities.Product;

import java.math.BigDecimal;

public record OrderItemDTO(ProductDTO product, Integer amount, BigDecimal unitPrice, String notes) {

    public OrderItem toItem(){
        return new OrderItem(
                new Product(
                        this.product().id(),
                        this.product().category(),
                        this.product().name(),
                        this.product().price(),
                        this.product().description(),
                        this.product().active(),
                        this.product().createdAt(),
                        this.product().updatedAt()
                ),
                this.amount(),
                this.unitPrice(),
                this.notes()
        );
    }

    public static OrderItemDTO fromItem(OrderItem orderItem){
        return new OrderItemDTO(ProductDTO.fromProduct(orderItem.getProduct()), orderItem.getAmount(), orderItem.getUnitPrice(), orderItem.getNotes());
    }
}
