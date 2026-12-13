package com.spring.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "grades")
public class GradeEntity {

    @Id
    @Column(name = "grade_id", length = 36, nullable = false)
    private String gradeId;

    @Column(name = "points", precision = 8, scale = 2, nullable = false)
    private BigDecimal points;

    @Column(name = "feedback", columnDefinition = "TEXT")
    private String feedback;

    @Column(name = "is_returned", nullable = false, insertable = false)
    private boolean isReturned;
    
    @Column(name = "returned_at")
    private LocalDateTime returnedAt;

    @Column(name = "graded_at", nullable = false,
            insertable = false, updatable = false)
    private LocalDateTime gradedAt;

    @Column(name = "updated_at",
            insertable = false, updatable = false)
    private LocalDateTime updatedAt;
    
    

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_submission_id", nullable = false)
    private AssignmentSubmissionEntity submission;
}