package com.microservices.order_service.Repository.Entity;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter  
@Entity()
@Table(name = "tb_user")
@NoArgsConstructor
public class UserEntity {
    @GeneratedValue (generator = "UUID")
    @Id
    private UUID id;
    @NotNull 
    @Column(unique = true)
    private String username;
    @NotNull 
    private String name;
    @NotNull 
    private String password;
    @CreationTimestamp 
    private LocalDateTime creationDateTime;
}
