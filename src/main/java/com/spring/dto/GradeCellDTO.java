
package com.spring.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GradeCellDTO {

    private String assignmentId;
    private String assignmentTitle;
    private BigDecimal assignmentPoints;

    private String submissionId;
    private String submissionStatus;

    private String gradeId;
    private BigDecimal points;
    private boolean isReturned;
}
