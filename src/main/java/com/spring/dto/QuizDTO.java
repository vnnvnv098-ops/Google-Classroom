
package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuizDTO {

    private String quizId;
    private String title;
    private String instructions;
    private BigDecimal totalPoints;
    private LocalDateTime dueDate;
    private Integer timeLimitMinutes;

    private boolean isArchived;
    private boolean isDeleted;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String classroomId;
    private String userId;
 // Date Display
    private String dueDateDisplay;
}
