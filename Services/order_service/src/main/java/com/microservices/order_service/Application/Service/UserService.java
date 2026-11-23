package com.microservices.order_service.Application.Service;

import org.springframework.stereotype.Service;

import com.microservices.order_service.Application.Exception.Exception;
import com.microservices.order_service.Application.Model.UserModel;
import com.microservices.order_service.Repository.UserRepository;

import at.favre.lib.crypto.bcrypt.BCrypt;


@Service
public class UserService {

    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
 
    public void createUser(UserModel userModel){

        boolean existUser = userRepository.existsByUsername(userModel.getUsername());

        if (existUser) {throw new Exception("This user already exists.");} 
        
        String passwordHashed = BCrypt.withDefaults()
            .hashToString(12, userModel.getPassword().toCharArray());
        
        userModel.setPassword(passwordHashed);    

        userRepository.save(userModel);
    }

}
