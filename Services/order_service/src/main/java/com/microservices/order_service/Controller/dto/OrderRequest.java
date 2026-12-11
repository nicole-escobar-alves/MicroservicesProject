package com.microservices.order_service.controller.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrderRequest {

    private BigDecimal totalAmount;
}
