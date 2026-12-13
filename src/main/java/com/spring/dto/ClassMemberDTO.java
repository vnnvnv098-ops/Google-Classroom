package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClassMemberDTO {

    private String memberId;
    private String memberRole;
    private LocalDateTime joinedAt;
    private String status;
    private String classroomId;
    private String userId;
    private String userName;
}