package com.microservices.order_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.order_service.application.service.UserService;
import com.microservices.order_service.controller.dto.UserRequest;
import com.microservices.order_service.controller.mapper.UserControllerMapper;
import com.microservices.order_service.domain.model.User;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/User")
public class UserController {

    private final UserService userService;
    private final UserControllerMapper UserControllerMapper;

    public UserController(UserService userService, UserControllerMapper UserControllerMapper) {
        this.userService = userService;
        this.UserControllerMapper = UserControllerMapper;
    }

    @PostMapping("/")
    public ResponseEntity<Void> createUser(@RequestBody @Valid UserRequest request) {

        User user = UserControllerMapper.fromRequest(request);

        userService.createUser(user);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
