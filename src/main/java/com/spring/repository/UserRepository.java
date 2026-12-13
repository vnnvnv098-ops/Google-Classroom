package com.spring.repository;

import com.spring.entity.UserEntity;

public interface UserRepository {

    public String saveUser(UserEntity entity);

    public UserEntity getByUserId(String userId);

    public UserEntity getByEmail(String email);

}