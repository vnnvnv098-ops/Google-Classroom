package com.spring.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.QuestionOptionDTO;
import com.spring.entity.QuestionEntity;
import com.spring.entity.QuestionOptionEntity;
import com.spring.mapper.QuestionOptionMapper;
import com.spring.repository.QuestionOptionRepository;
import com.spring.repository.QuestionRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class QuestionOptionServiceImpl implements QuestionOptionService {

    private final QuestionOptionRepository questionOptionRepository;
    private final QuestionRepository questionRepository;
    private final QuestionOptionMapper questionOptionMapper;

    // Create Option
    @Override
    public String createOption(QuestionOptionDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException("Option information is required");
        }

        if (dto.getOptionText() == null || dto.getOptionText().trim().isEmpty()) {
            throw new IllegalArgumentException("Option text is required");
        }

        if (dto.getQuestionId() == null || dto.getQuestionId().trim().isEmpty()) {
            throw new IllegalArgumentException("Question ID is required");
        }

        QuestionEntity question =
                questionRepository.getByQuestionId(dto.getQuestionId());

        if (question == null) {
            throw new IllegalArgumentException("Question not found");
        }

        QuestionOptionEntity entity = questionOptionMapper.toEntity(dto);

        entity.setOptionId(UUID.randomUUID().toString());
        entity.setOptionText(dto.getOptionText().trim());
        entity.setQuestion(question);

        return questionOptionRepository.saveOption(entity);
    }

    // Get Option By ID
    @Override
    @Transactional(readOnly = true)
    public QuestionOptionDTO getByOptionId(String optionId) {

        if (optionId == null || optionId.trim().isEmpty()) {
            return null;
        }

        QuestionOptionEntity entity =
                questionOptionRepository.getByOptionId(optionId);

        return questionOptionMapper.toDTO(entity);
    }

    // Get Options By Question ID
    @Override
    @Transactional(readOnly = true)
    public List<QuestionOptionDTO> getOptionsByQuestionId(String questionId) {

        List<QuestionOptionEntity> entities =
                questionOptionRepository.getOptionsByQuestionId(questionId);

        List<QuestionOptionDTO> dtos = new ArrayList<>();

        for (QuestionOptionEntity entity : entities) {
            dtos.add(questionOptionMapper.toDTO(entity));
        }

        return dtos;
    }

    // Update Option
    @Override
    public boolean updateOption(QuestionOptionDTO dto) {

        if (dto == null || dto.getOptionId() == null
                || dto.getOptionId().trim().isEmpty()) {
            return false;
        }

        QuestionOptionEntity entity =
                questionOptionRepository.getByOptionId(dto.getOptionId());

        if (entity == null) {
            return false;
        }

        if (dto.getOptionText() == null || dto.getOptionText().trim().isEmpty()) {
            throw new IllegalArgumentException("Option text is required");
        }

        entity.setOptionText(dto.getOptionText().trim());
        entity.setCorrect(dto.isCorrect());
        entity.setDisplayOrder(dto.getDisplayOrder());

        questionOptionRepository.updateOption(entity);

        return true;
    }

    // Delete Option
    @Override
    public boolean deleteOption(String optionId) {

        if (optionId == null || optionId.trim().isEmpty()) {
            return false;
        }

        QuestionOptionEntity entity =
                questionOptionRepository.getByOptionId(optionId);

        if (entity == null) {
            return false;
        }

        // Do not delete an option that is already used in responses
        if (entity.getResponses() != null && !entity.getResponses().isEmpty()) {
            return false;
        }

        questionOptionRepository.deleteOption(entity);

        return true;
    }
}