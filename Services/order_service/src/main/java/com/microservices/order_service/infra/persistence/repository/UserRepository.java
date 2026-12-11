package com.microservices.order_service.infra.persistence.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.microservices.order_service.domain.model.User;
import com.microservices.order_service.infra.persistence.entity.UserEntity;
import com.microservices.order_service.infra.persistence.intefaces.JpaUserRepository;
import com.microservices.order_service.infra.persistence.mapper.UserMapper;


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
    public User save(User user) {

        UserEntity entity = userMapper.toEntity(user);
        UserEntity savedEntity = jpaRepository.save(entity);
        
        return userMapper.fromEntity(savedEntity);
    }

@   Transactional(readOnly = true) //It's just consult
    public boolean existsByUsername(String username){

        return jpaRepository.existsByUsername(username);
    }
    
    @Transactional
    public Optional<User> findByUsername(String username){

        return jpaRepository.findByUsername(username)
            .map(userMapper::fromEntity);
    }

}
