package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TopicDTO {

    private String topicId;
    private String topicName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String classroomId;
}