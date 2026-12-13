package com.spring.entity;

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
@Table(name = "quiz_options")
public class QuizOptionEntity {

    @Id
    @Column(name = "quiz_option_id", length = 36, nullable = false)
    private String quizOptionId;

    @Column(name = "option_text", length = 500, nullable = false)
    private String optionText;

    @Column(name = "is_correct", nullable = false
            )
    private boolean isCorrect;

    @Column(name = "display_order")
    private Integer displayOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_questions_id", nullable = false)
    private QuizQuestionEntity quizQuestion;
}