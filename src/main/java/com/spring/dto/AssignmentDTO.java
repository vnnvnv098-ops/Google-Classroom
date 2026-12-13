
package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssignmentDTO {

    private String assignmentId;
    private String title;
    private String instruction;
    private BigDecimal points;
    private LocalDateTime dueDate;

    private boolean isArchived;
    private boolean isDeleted;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String classroomId;
    private String userId;
    private String topicId;
 // Date Display
    private String dueDateDisplay;
}
