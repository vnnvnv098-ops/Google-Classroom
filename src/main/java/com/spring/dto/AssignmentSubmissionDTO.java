
package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssignmentSubmissionDTO {

    private String submissionId;

    private String textResponse;

    private String status;

    private LocalDateTime submittedAt;

    private LocalDateTime unsubmittedAt;

    private BigDecimal marks;

    private String privateFeedback;

    private LocalDateTime returnedAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Assignment information
    private String assignmentId;

    private String assignmentTitle;

    private BigDecimal assignmentPoints;

    private LocalDateTime dueDate;

    // Student information
    private String userId;

    private String userName;

    // Submission attachments
    private List<SubmissionAttachmentDTO> attachments = new ArrayList<>();
    
    
}
