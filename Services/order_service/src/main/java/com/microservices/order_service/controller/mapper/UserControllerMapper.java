package com.microservices.order_service.controller.mapper;

import org.springframework.stereotype.Component;

import com.microservices.order_service.controller.dto.UserRequest;
import com.microservices.order_service.domain.model.User;


@Component 
public class UserControllerMapper {

    public User fromRequest(UserRequest request)
    {

        if(request == null) return null;

        User newUser = new User(
            request.getUsername(),
            request.getName(),
            request.getPassword()
        );

        return newUser;
    }
    
}
