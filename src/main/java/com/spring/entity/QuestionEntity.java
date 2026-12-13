package com.spring.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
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
@Table(name = "questions")
public class QuestionEntity {

    @Id
    @Column(name = "question_id", length = 36, nullable = false)
    private String questionId;

    @Column(name = "title", length = 255, nullable = false)
    private String title;

    @Column(name = "instructions", columnDefinition = "TEXT", nullable = false)
    private String instructions;

    @Enumerated(EnumType.STRING)
    @Column(name = "question_type", nullable = false)
    private QuestionType questionType;

    @Column(name = "points", precision = 8, scale = 2)
    private BigDecimal points;

    @Enumerated(EnumType.STRING)
    @Column(name = "visibility")
    private Visibility visibility;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "is_graded", nullable = false,
            insertable = false)
    private boolean isGraded;

    @Column(name = "is_archived", nullable = false,
            insertable = false)
    private boolean isArchived;

    @Column(name = "is_deleted", nullable = false,
            insertable = false)
    private boolean isDeleted;

    @Column(name = "created_at", nullable = false,
            insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at",
            insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classrooms_id", nullable = false)
    private ClassroomEntity classroom;

    public enum QuestionType {
        SHORT_ANSWER,
        MULTIPLE_CHOICE
    }

    public enum Visibility {
        PRIVATE,
        PUBLIC_TO_CLASS
    }
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topic_id")
    private TopicEntity topic;
}