package com.fastfood.api.infrastructure.persistence;

import com.fastfood.api.infrastructure.persistence.entities.OrderItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SpringOrderItemRepository extends JpaRepository<OrderItemEntity, Long> {
}
