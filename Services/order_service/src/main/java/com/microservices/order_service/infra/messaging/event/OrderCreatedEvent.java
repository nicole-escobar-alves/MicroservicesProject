package com.microservices.order_service.infra.messaging.event;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderCreatedEvent {
    
    private UUID eventId;
    private UUID orderId;
    private BigDecimal amount;
    private Instant createdAt;


    public OrderCreatedEvent(UUID orderId, BigDecimal amount) {
        this.eventId = UUID.randomUUID();
        this.orderId = orderId;
        this.amount = amount;
        this.createdAt = Instant.now();
    }
}
