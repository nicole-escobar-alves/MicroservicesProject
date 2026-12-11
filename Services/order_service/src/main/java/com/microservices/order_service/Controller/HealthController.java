package com.microservices.order_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@RestController
@RequestMapping("/health")
@SecurityRequirement(name = "basicAuth") 
public class HealthController {

    @GetMapping("/")
    public ResponseEntity CheckHealth(){
        return ResponseEntity.ok().build();
    }
}
