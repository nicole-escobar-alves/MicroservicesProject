package com.microservices.order_service.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


import org.springframework.web.bind.annotation.RequestBody;

import com.microservices.order_service.application.service.OrderService;
import com.microservices.order_service.controller.dto.OrderRequest;
import com.microservices.order_service.controller.mapper.OrderControllerMapper;
import com.microservices.order_service.domain.model.Order;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@RestController
@RequestMapping("/order")
@SecurityRequirement(name = "basicAuth") 
public class OrderController {

    private OrderService orderService;
    private OrderControllerMapper orderControllerMapper;

    public OrderController(OrderService orderService, OrderControllerMapper orderControllerMapper)
    {
        this.orderService = orderService;
        this.orderControllerMapper = orderControllerMapper;
    }
    @PostMapping("/")
    public ResponseEntity<Void> CreateOrder(@RequestBody OrderRequest request, HttpServletRequest httpRequest ){

        UUID userId = (UUID) httpRequest.getAttribute("userId");
   
        Order order = orderControllerMapper.fromRequest(request, userId);

        orderService.createOrder(order);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/")
    public ResponseEntity<List<Order>> GetListOrders(HttpServletRequest httpRequest ){

        UUID userId = (UUID) httpRequest.getAttribute("userId");

        List<Order> ordersList = orderService.listOrders(userId.toString());

        return ResponseEntity.status(HttpStatus.OK).body(ordersList);
    }
    
}
