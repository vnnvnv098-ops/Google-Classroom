package com.spring.mapper;

import com.spring.dto.UserDTO;
import com.spring.entity.UserEntity;

public class UserMapper {

    public static UserEntity toUserEntity(UserDTO dto) {

        UserEntity entity = new UserEntity();

        entity.setUserId(dto.getUserId());
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        entity.setVerified(false);
        entity.setCreatedAt(dto.getCreatedAt());

        return entity;
    }

    public static UserDTO toUserDTO(UserEntity entity) {

        UserDTO dto = new UserDTO();

        dto.setUserId(entity.getUserId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());
        dto.setVerified(entity.isVerified());
        dto.setCreatedAt(entity.getCreatedAt());

        if (entity.getRole() != null) {
            dto.setRoleId(entity.getRole().getRoleId());
        }

        return dto;
    }
}