package com.spring.repository;

import java.util.List;

import com.spring.entity.QuestionResponseEntity;

public interface QuestionResponseRepository {

    String saveResponse(QuestionResponseEntity entity);

    QuestionResponseEntity getByResponseId(String responseId);

    List<QuestionResponseEntity> getResponsesByQuestionId(String questionId);

    List<QuestionResponseEntity> getResponsesByUserId(String userId);

    QuestionResponseEntity getByQuestionIdAndUserId(
            String questionId, String userId);

    // Teacher Question Review
    List<QuestionResponseEntity> getResponsesByClassroomIdAndStatus(
            String classroomId, QuestionResponseEntity.ResponseStatus status);

    void updateResponse(QuestionResponseEntity entity);

    void deleteResponse(QuestionResponseEntity entity);
}