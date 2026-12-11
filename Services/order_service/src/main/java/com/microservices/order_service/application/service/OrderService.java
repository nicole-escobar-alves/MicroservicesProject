package com.microservices.order_service.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.microservices.order_service.domain.model.Order;
import com.microservices.order_service.infra.messaging.event.OrderCreatedEvent;
import com.microservices.order_service.infra.messaging.publisher.OrderPublisher;
import com.microservices.order_service.infra.persistence.repository.OrderRepository;


@Service 
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderPublisher orderPublisher;

    public OrderService(OrderRepository orderRepository, OrderPublisher orderPublisher){
        this.orderRepository = orderRepository;
        this.orderPublisher = orderPublisher;
    }
 
    public void createOrder(Order order){

        try{

        OrderCreatedEvent event = new OrderCreatedEvent(
            order.getId(),
            order.getTotalAmount()
        );

        orderPublisher.publishOrder(event);

        orderRepository.save(order);

        }catch (Exception e){
            System.out.println("Error saving order: " + e.getMessage());
        }
        

    }
    
    public List<Order> listOrders(String userId){

        return orderRepository.listOrdersByUserId(userId);
    }

}
