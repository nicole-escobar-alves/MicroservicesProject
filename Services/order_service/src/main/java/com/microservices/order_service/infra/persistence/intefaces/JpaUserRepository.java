package com.microservices.order_service.infra.persistence.intefaces;

import java.util.Optional;

import com.microservices.order_service.infra.persistence.entity.UserEntity;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaUserRepository extends JpaRepository<UserEntity, UUID> {

    boolean existsByUsername(String username);

    Optional<UserEntity> findByUsername(String username);
}
