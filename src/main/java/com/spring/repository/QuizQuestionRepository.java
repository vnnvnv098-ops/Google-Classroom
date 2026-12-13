
package com.spring.repository;

import java.util.List;

import com.spring.entity.QuizQuestionEntity;

public interface QuizQuestionRepository {

    String saveQuizQuestion(QuizQuestionEntity entity);

    QuizQuestionEntity getByQuizQuestionId(String quizQuestionId);

    List<QuizQuestionEntity> getQuestionsByQuizId(String quizId);

    void updateQuizQuestion(QuizQuestionEntity entity);

    void deleteQuizQuestion(QuizQuestionEntity entity);
}
