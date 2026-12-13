package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClassroomDTO {

    private String classroomId;
    private String name;
    private String section;
    private String subject;
    private String room;
    private String description;
    private String classCode;
    private LocalDateTime createdAt;
    private String userId;
    private boolean archived;
}