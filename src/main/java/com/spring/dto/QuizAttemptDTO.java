
package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuizAttemptDTO {

    private String attemptId;
    private Integer attemptNumber;
    private String status;
    private BigDecimal totalMarks;
    private LocalDateTime submittedAt;
    private LocalDateTime gradedAt;

    private String userId;
    private String quizId;
    private String studentName;
}
