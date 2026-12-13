package com.spring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentQuizOptionDTO {

    private String quizOptionId;
    private String optionText;
    private Integer displayOrder;
    private String quizQuestionId;
}