package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuestionResponseDTO {

    private String responseId;
    private String answerText;
    private BigDecimal marks;
    private String feedback;
    private String status;

    private LocalDateTime submittedAt;
    private LocalDateTime returnedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String questionId;
    private String questionTitle;

    private String userId;
    private String userName;

    private String optionId;
    private String optionText;
    private String classroomId;
    private String questionType;
    
    private BigDecimal questionPoints;
}