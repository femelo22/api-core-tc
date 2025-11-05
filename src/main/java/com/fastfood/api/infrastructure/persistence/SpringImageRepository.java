package com.fastfood.api.infrastructure.persistence;

import com.fastfood.api.infrastructure.persistence.entities.ImageEntity;
import com.fastfood.api.infrastructure.persistence.entities.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringImageRepository extends JpaRepository<ImageEntity, Long> {
    Page<ImageEntity> findAllByProduct(ProductEntity product, Pageable pageable);
}