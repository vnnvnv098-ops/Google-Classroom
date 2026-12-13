package com.spring.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "quizzes")
public class QuizEntity {

    @Id
    @Column(name = "quiz_id", length = 36, nullable = false)
    private String quizId;

    @Column(name = "title", length = 255, nullable = false)
    private String title;

    @Column(name = "instructions", columnDefinition = "TEXT")
    private String instructions;

    @Column(name = "total_points", precision = 8, scale = 2,
            nullable = false, insertable = false)
    private BigDecimal totalPoints;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "time_limit_minutes")
    private Integer timeLimitMinutes;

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
    @JoinColumn(name = "classrooms_id", nullable = false)
    private ClassroomEntity classroom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_user_id", nullable = false)
    private UserEntity user;

    @OneToMany(mappedBy = "quiz")
    private List<QuizQuestionEntity> questions = new ArrayList<>();

    @OneToMany(mappedBy = "quiz")
    private List<QuizAttemptEntity> attempts = new ArrayList<>();
}