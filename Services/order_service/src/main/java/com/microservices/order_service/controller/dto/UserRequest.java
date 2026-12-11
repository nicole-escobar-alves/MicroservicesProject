package com.microservices.order_service.controller.dto;

import lombok.Data;

@Data
public class UserRequest {

    private String username;
    private String name;
    private String password;

}
