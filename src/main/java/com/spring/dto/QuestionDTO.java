package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuestionDTO {

    private String questionId;
    private String title;
    private String instructions;
    private String questionType;
    private BigDecimal points;
    private String visibility;
    private LocalDateTime dueDate;
    private String dueDateDisplay;

    private boolean isGraded;
    private boolean isArchived;
    private boolean isDeleted;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String classroomId;
    private String userId;
    
    private String topicId;
}