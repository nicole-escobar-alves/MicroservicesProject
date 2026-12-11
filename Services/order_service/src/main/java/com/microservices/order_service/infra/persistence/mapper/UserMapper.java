package com.microservices.order_service.infra.persistence.mapper;

import org.springframework.stereotype.Component;

import com.microservices.order_service.domain.model.User;
import com.microservices.order_service.infra.persistence.entity.UserEntity;


@Component 
public class UserMapper {

    public User fromEntity(UserEntity userEntity)
    {
        if(userEntity == null) return null;

        User user = new User(
            userEntity.getUsername(), 
            userEntity.getName(), 
            userEntity.getPassword()
        );

        user.setId(userEntity.getId());
        user.setCreationDateTime(userEntity.getCreationDateTime());

        return user;
    }

    public UserEntity toEntity(User user)
    {
        UserEntity userEntity = new UserEntity();
            userEntity.setUsername(user.getUsername());
            userEntity.setName(user.getName());
            userEntity.setPassword(user.getPassword());

        return userEntity;
    }

}
