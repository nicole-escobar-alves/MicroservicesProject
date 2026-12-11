package com.microservices.order_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import at.favre.lib.crypto.bcrypt.BCrypt;

@SpringBootApplication
public class OrderServiceApplication {

	public static void main(String[] args) {

		String hash = BCrypt.withDefaults()
                .hashToString(12, "12345678".toCharArray());
		
		System.out.println("AQUIII " + hash);

		SpringApplication.run(OrderServiceApplication.class, args);
	}

}
