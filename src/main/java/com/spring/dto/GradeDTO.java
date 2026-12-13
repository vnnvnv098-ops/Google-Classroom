
package com.spring.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GradeDTO {

    private String gradeId;

    private BigDecimal points;

    private String feedback;

    private boolean isReturned;

    private LocalDateTime returnedAt;

    private LocalDateTime gradedAt;

    private LocalDateTime updatedAt;

    private String teacherId;

    private String submissionId;
}
