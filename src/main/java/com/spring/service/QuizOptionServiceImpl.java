
package com.spring.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.QuizOptionDTO;
import com.spring.dto.StudentQuizOptionDTO;
import com.spring.entity.QuizOptionEntity;
import com.spring.entity.QuizQuestionEntity;
import com.spring.mapper.QuizOptionMapper;
import com.spring.repository.QuizOptionRepository;
import com.spring.repository.QuizQuestionRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class QuizOptionServiceImpl implements QuizOptionService {

    private final QuizOptionRepository quizOptionRepository;
    private final QuizQuestionRepository quizQuestionRepository;
    private final QuizOptionMapper quizOptionMapper;

    // Create Quiz Option
    @Override
    public String createQuizOption(QuizOptionDTO dto) {

        if (dto == null
                || dto.getOptionText() == null
                || dto.getOptionText().trim().isEmpty()
                || dto.getQuizQuestionId() == null) {

            throw new IllegalArgumentException(
                    "Invalid quiz option data");
        }

        // Get Question
        QuizQuestionEntity question =
                quizQuestionRepository.getByQuizQuestionId(
                        dto.getQuizQuestionId());

        if (question == null) {
            throw new IllegalArgumentException(
                    "Quiz question not found");
        }
        if (question.getQuestionType()
                == QuizQuestionEntity.QuestionType.SHORT_ANSWER) {

            throw new IllegalArgumentException(
                    "Short answer question cannot have options");
        }
        // Convert DTO to Entity
        QuizOptionEntity entity =
                quizOptionMapper.toEntity(dto);

        entity.setQuizOptionId(UUID.randomUUID().toString());
        entity.setOptionText(dto.getOptionText().trim());
        entity.setQuizQuestion(question);
        entity.setCorrect(dto.isCorrect());

        return quizOptionRepository.saveQuizOption(entity);
    }

    // Get Quiz Option By ID
    @Override
    @Transactional(readOnly = true)
    public QuizOptionDTO getByQuizOptionId(
            String quizOptionId) {

        QuizOptionEntity entity =
                quizOptionRepository.getByQuizOptionId(
                        quizOptionId);

        if (entity == null) {
            return null;
        }

        return quizOptionMapper.toDTO(entity);
    }

    // Get Options By Question ID
    @Override
    @Transactional(readOnly = true)
    public List<QuizOptionDTO> getOptionsByQuestionId(
            String quizQuestionId) {

        List<QuizOptionEntity> entities =
                quizOptionRepository.getOptionsByQuestionId(
                        quizQuestionId);

        List<QuizOptionDTO> dtos = new ArrayList<>();

        for (QuizOptionEntity entity : entities) {
            dtos.add(quizOptionMapper.toDTO(entity));
        }

        return dtos;
    }

    // Update Quiz Option
    @Override
    public boolean updateQuizOption(QuizOptionDTO dto) {

        if (dto == null
                || dto.getQuizOptionId() == null
                || dto.getOptionText() == null
                || dto.getOptionText().trim().isEmpty()) {

            return false;
        }

        // Get Existing Option
        QuizOptionEntity entity =
                quizOptionRepository.getByQuizOptionId(
                        dto.getQuizOptionId());

        if (entity == null) {
            return false;
        }

        entity.setOptionText(dto.getOptionText().trim());
        entity.setCorrect(dto.isCorrect());
        entity.setDisplayOrder(dto.getDisplayOrder());

        quizOptionRepository.updateQuizOption(entity);

        return true;
    }

    // Delete Quiz Option
    @Override
    public boolean deleteQuizOption(String quizOptionId) {

        QuizOptionEntity entity =
                quizOptionRepository.getByQuizOptionId(
                        quizOptionId);

        if (entity == null) {
            return false;
        }

        quizOptionRepository.deleteQuizOption(entity);

        return true;
    }
 // Get Student Options By Question ID
    @Override
    @Transactional(readOnly = true)
    public List<StudentQuizOptionDTO> getStudentOptionsByQuestionId(
            String quizQuestionId) {

        List<QuizOptionEntity> entities =
                quizOptionRepository.getOptionsByQuestionId(
                        quizQuestionId);

        List<StudentQuizOptionDTO> dtos = new ArrayList<>();

        for (QuizOptionEntity entity : entities) {
            dtos.add(quizOptionMapper.toStudentDTO(entity));
        }

        return dtos;
    }
}
