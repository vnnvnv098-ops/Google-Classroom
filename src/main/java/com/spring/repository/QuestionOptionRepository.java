package com.spring.repository;

import java.util.List;

import com.spring.entity.QuestionOptionEntity;

public interface QuestionOptionRepository {

    String saveOption(QuestionOptionEntity entity);

    QuestionOptionEntity getByOptionId(String optionId);

    List<QuestionOptionEntity> getOptionsByQuestionId(String questionId);

    void updateOption(QuestionOptionEntity entity);

    void deleteOption(QuestionOptionEntity entity);
}