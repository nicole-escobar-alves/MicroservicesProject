package com.microservices.order_service.Repository.Mapper;

import org.springframework.stereotype.Component;

import com.microservices.order_service.Application.Model.UserModel;
import com.microservices.order_service.Repository.Entity.UserEntity;

@Component 
public class UserMapper {

    public UserModel fromEntity(UserEntity userEntity)
    {
        if(userEntity == null) return null;

        UserModel userModel = new UserModel(
            userEntity.getUsername(), 
            userEntity.getName(), 
            userEntity.getPassword());

        return userModel;
    }

    public UserEntity toEntity(UserModel user)
    {
        UserEntity userEntity = new UserEntity();
            userEntity.setUsername(user.getUsername());
            userEntity.setName(user.getName());
            userEntity.setPassword(user.getPassword());

        return userEntity;
    }

}
