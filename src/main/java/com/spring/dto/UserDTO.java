package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {

    private String userId;

    private String name;

    private String email;

    private String password;

    private boolean isVerified;

    private LocalDateTime createdAt;

    private String roleId;
    // Add this field
    private String roleName;

}