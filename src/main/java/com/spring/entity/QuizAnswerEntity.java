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
@Table(name = "quiz_answers")
public class QuizAnswerEntity {

    @Id
    @Column(name = "quiz_answer_id", length = 36, nullable = false)
    private String quizAnswerId;

    @Column(name = "answer_text", columnDefinition = "TEXT")
    private String answerText;

    @Column(name = "marks", precision = 8, scale = 2)
    private BigDecimal marks;

    @Column(name = "is_correct")
    private Boolean isCorrect;

    @Column(name = "feedback", columnDefinition = "TEXT")
    private String feedback;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at",
            insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_attempts_attempt_id", nullable = false)
    private QuizAttemptEntity quizAttempt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_questions_id", nullable = false)
    private QuizQuestionEntity quizQuestion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_options_id")
    private QuizOptionEntity quizOption;
}