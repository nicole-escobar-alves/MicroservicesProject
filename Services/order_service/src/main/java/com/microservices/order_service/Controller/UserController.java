package com.microservices.order_service.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.order_service.Application.Model.UserModel;
import com.microservices.order_service.Application.Service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/User")
public class UserController {
 
    private UserService userService;

    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/")
    public ResponseEntity<Void> createUser(@RequestBody @Valid UserModel userModel) {
        
        userService.createUser(userModel);
        
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
