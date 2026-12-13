
package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuizAnswerDTO {

    private String quizAnswerId;
    private String answerText;
    private BigDecimal marks;
    private Boolean isCorrect;
    private String feedback;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String attemptId;
    private String quizQuestionId;
    private String quizOptionId;
    
    private String questionText;
    private String questionType;
    private BigDecimal questionPoints;

    private String selectedOptionText;
    private String correctOptionText;
}
