package com.microservices.order_service.application.service;

import org.springframework.stereotype.Service;

import com.microservices.order_service.domain.model.User;
import com.microservices.order_service.infra.persistence.repository.UserRepository;

import at.favre.lib.crypto.bcrypt.BCrypt;


@Service
public class UserService {

    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
 
    public void createUser(User user) {

        boolean ifExistUser = userRepository.existsByUsername(user.getUsername());

        if (ifExistUser) { throw new RuntimeException("This user already exists.");} 
        
        String encryptedPassword = BCrypt.withDefaults()
            .hashToString(12, user.getPassword().toCharArray());
    

        user.setPassword(encryptedPassword);    

        userRepository.save(user);
    }

}
