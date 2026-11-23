package com.microservices.order_service.Repository.Interface;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservices.order_service.Repository.Entity.UserEntity;

public interface JpaUserRepository extends JpaRepository<UserEntity, UUID> {

    boolean existsByUsername(String username);
}
