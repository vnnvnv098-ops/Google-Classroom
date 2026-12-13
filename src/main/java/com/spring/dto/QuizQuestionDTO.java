
package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuizQuestionDTO {

    private String quizQuestionId;
    private String questionText;
    private String questionType;
    private BigDecimal points;
    private Integer displayOrder;
    private LocalDateTime createdAt;

    private String quizId;
    
    private Boolean isCorrect;
}
