package com.spring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentQuizAnswerDTO {

    private String quizAnswerId;
    private String answerText;

    private String attemptId;
    private String quizQuestionId;
    private String quizOptionId;
}