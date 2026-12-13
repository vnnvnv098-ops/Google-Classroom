
package com.spring.repository;

import java.util.List;

import com.spring.entity.QuizAnswerEntity;

public interface QuizAnswerRepository {

    String saveQuizAnswer(QuizAnswerEntity entity);

    QuizAnswerEntity getByQuizAnswerId(String quizAnswerId);

    QuizAnswerEntity getAnswerByAttemptIdAndQuestionId(
            String attemptId, String quizQuestionId);

    List<QuizAnswerEntity> getAnswersByAttemptId(String attemptId);

    void updateQuizAnswer(QuizAnswerEntity entity);

    void deleteQuizAnswer(QuizAnswerEntity entity);
}
