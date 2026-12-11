package com.microservices.order_service.infra.messaging.publisher;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.microservices.order_service.infra.messaging.config.RabbitMQConfig;
import com.microservices.order_service.infra.messaging.event.OrderCreatedEvent;


@Service
public class OrderPublisher {

    private final RabbitTemplate rabbitTemplate;

    public OrderPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishOrder(OrderCreatedEvent event) {

        try{
            
            rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                event
            );

        }catch (Exception e){
            System.out.println("Error publishing order event: " + e.getMessage());
        }

    }

}
