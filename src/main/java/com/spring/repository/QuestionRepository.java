package com.spring.repository;

import java.util.List;

import com.spring.entity.QuestionEntity;

public interface QuestionRepository {

    String saveQuestion(QuestionEntity entity);

    QuestionEntity getByQuestionId(String questionId);

    List<QuestionEntity> getQuestionsByClassroomId(String classroomId);

    List<QuestionEntity> getStudentQuestionsByClassroomId(
            String classroomId);

    void updateQuestion(QuestionEntity entity);

    void deleteQuestion(QuestionEntity entity);
}