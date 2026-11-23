package com.microservices.order_service.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.microservices.order_service.Application.Model.UserModel;
import com.microservices.order_service.Repository.Entity.UserEntity;
import com.microservices.order_service.Repository.Interface.JpaUserRepository;
import com.microservices.order_service.Repository.Mapper.UserMapper;

@Repository
public class UserRepository {

    private final JpaUserRepository jpaRepository;
    private final UserMapper userMapper;

    public UserRepository(
        JpaUserRepository jpaRepository,
        UserMapper userMapper)
    {
        this.jpaRepository = jpaRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserModel save(UserModel user) {

        UserEntity entity = userMapper.toEntity(user);
        UserEntity savedEntity = jpaRepository.save(entity);
        
        return userMapper.fromEntity(savedEntity);
    }
@   Transactional(readOnly = true) //It's just consult
    public boolean existsByUsername(String username){

        boolean response = jpaRepository.existsByUsername(username);

        return response;
    }

}
