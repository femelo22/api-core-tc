package com.fastfood.api.infrastructure.persistence;

import com.fastfood.api.infrastructure.persistence.entities.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringClientRepository extends JpaRepository<ClientEntity, Long> {
    Optional<ClientEntity> findByCpf(String cpf);

    boolean existsByEmailOrCpf(String email, String cpf);
}
