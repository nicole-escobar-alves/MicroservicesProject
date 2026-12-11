package com.microservices.order_service.infra.persistence.intefaces;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.microservices.order_service.infra.persistence.entity.OrderEntity;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface JpaOrderRepository extends JpaRepository<OrderEntity, UUID> {

    List<OrderEntity> findByUserId(UUID userId);

    @Modifying
    @Query("UPDATE OrderEntity o SET o.status = :status WHERE o.id = :orderId")
    int updateStatusById(
        @Param("orderId") UUID orderId,
        @Param("status") String status
    );
    
}
