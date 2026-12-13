
package com.spring.repository;

import java.util.List;

import com.spring.entity.QuizOptionEntity;

public interface QuizOptionRepository {

    String saveQuizOption(QuizOptionEntity entity);

    QuizOptionEntity getByQuizOptionId(String quizOptionId);

    List<QuizOptionEntity> getOptionsByQuestionId(
            String quizQuestionId);

    void updateQuizOption(QuizOptionEntity entity);

    void deleteQuizOption(QuizOptionEntity entity);
}
