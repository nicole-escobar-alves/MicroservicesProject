package com.microservices.order_service.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
 
@Data
public class User {     
    private UUID id;
    @Column(unique = true)
    private String username;
    private String name;
    private LocalDateTime creationDateTime;
    
    @NotBlank(message = "Password is required.")
    @Size(min = 8, max = 64, message = "The password must contain at least 8 and more than 64 characters")
    @Pattern(
       regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).*$",
       message = "The password must contain at lowercase letter, one uppercase letter and one number."
    )
    private String password;

    public User(String username, String name, String password){
        this.username = username;
        this.name = name;
        this.password = password;
    }
}
