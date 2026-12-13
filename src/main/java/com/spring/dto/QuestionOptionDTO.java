package com.spring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuestionOptionDTO {

    private String optionId;
    private String optionText;
    private boolean isCorrect;
    private Integer displayOrder;

    private String questionId;
}