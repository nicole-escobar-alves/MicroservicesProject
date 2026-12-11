package com.microservices.order_service.infra.persistence.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.microservices.order_service.domain.model.Order;
import com.microservices.order_service.infra.persistence.entity.OrderEntity;
import com.microservices.order_service.infra.persistence.intefaces.JpaOrderRepository;
import com.microservices.order_service.infra.persistence.mapper.OrderMapper;

@Repository
public class OrderRepository {

    private final JpaOrderRepository jpaRepository;
    private final OrderMapper orderMapper;

    public OrderRepository(
        JpaOrderRepository jpaRepository,
        OrderMapper orderMapper
    ){
        this.jpaRepository = jpaRepository;
        this.orderMapper = orderMapper;
    }

    @Transactional
    public Order save(Order order) {
        
        OrderEntity entity = orderMapper.toEntity(order);
     
        jpaRepository.save(entity);
        
        return orderMapper.fromEntity(entity);
    }

    @Transactional
    public List<Order> listOrdersByUserId(String userId) {
     
        List<OrderEntity> listOrderEntity = jpaRepository.findByUserId(UUID.fromString(userId));
        
        return orderMapper.fromEntityList(listOrderEntity);
    }

    @Transactional
    public void updateStatusByOrderId(UUID orderId, String status) {
        jpaRepository.updateStatusById(orderId, status);
    }
    
}
