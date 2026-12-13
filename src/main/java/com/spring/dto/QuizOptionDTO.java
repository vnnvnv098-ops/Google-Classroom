
package com.spring.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuizOptionDTO {

    private String quizOptionId;
    private String optionText;
    private boolean isCorrect;
    private Integer displayOrder;

    private String quizQuestionId;
}
