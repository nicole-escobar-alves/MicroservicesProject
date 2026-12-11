package com.microservices.order_service.controller.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.microservices.order_service.domain.model.Order;

import com.microservices.order_service.controller.dto.OrderRequest;


@Component 
public class OrderControllerMapper {

    public Order fromRequest(OrderRequest request, UUID userId)
    {
        if(request == null || userId == null) return null;

        Order order = new Order(
            userId,
            request.getTotalAmount()
        );

        return order;
    }
    
}
