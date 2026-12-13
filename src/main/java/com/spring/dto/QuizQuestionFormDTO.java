
package com.spring.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuizQuestionFormDTO {

    private String quizId;

    private List<QuestionForm> questions;

    @Getter
    @Setter
    public static class QuestionForm {

        // Existing Question ID (Edit Mode)
        private String quizQuestionId;

        private String questionText;

        private String questionType;

        private BigDecimal points;

        private Integer correctOptionIndex;

        private List<OptionForm> options;
    }

    @Getter
    @Setter
    public static class OptionForm {

        // Existing Option ID (Edit Mode)
        private String quizOptionId;

        private String optionText;
    }
}
