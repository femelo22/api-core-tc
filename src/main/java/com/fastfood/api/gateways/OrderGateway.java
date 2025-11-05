package com.fastfood.api.gateways;

import com.fastfood.api.commons.dtos.order.OrderDTO;
import com.fastfood.api.commons.dtos.order.OrderFilter;
import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public class OrderGateway {

    private DataSource dataSource;

    public OrderGateway(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public static OrderGateway build(DataSource dataSource) {
        return new OrderGateway(dataSource);
    }

    public Order create(Order order){
        return this.dataSource.createOrder(OrderDTO.fromOrder(order));
    }

    public Page<Order> findAllByFilter(OrderFilter filter, Pageable pageable){
        return this.dataSource.findAllOrderByFilter(filter, pageable);
    }

    public Order findById(Long id){
        return this.dataSource.findOrderById(id);
    }

    public void save(Order order){
        this.dataSource.saveOrder(order);
    }
}
