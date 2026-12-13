package com.spring.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.QuestionDTO;
import com.spring.entity.ClassroomEntity;
import com.spring.entity.QuestionEntity;
import com.spring.entity.QuestionEntity.QuestionType;
import com.spring.entity.QuestionEntity.Visibility;
import com.spring.entity.QuestionOptionEntity;
import com.spring.entity.TopicEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.QuestionMapper;
import com.spring.repository.ClassroomRepository;
import com.spring.repository.QuestionOptionRepository;
import com.spring.repository.QuestionRepository;
import com.spring.repository.TopicRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionOptionRepository questionOptionRepository;
    private final ClassroomRepository classroomRepository;
    private final UserRepository userRepository;
    private final QuestionMapper questionMapper;
    private final TopicRepository topicRepository;

    // Create Question
    @Override
    public String createQuestion(QuestionDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException("Question information is required");
        }

        if (dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Question title is required");
        }

        if (dto.getInstructions() == null || dto.getInstructions().trim().isEmpty()) {
            throw new IllegalArgumentException("Question instructions are required");
        }

        if (dto.getClassroomId() == null || dto.getClassroomId().trim().isEmpty()) {
            throw new IllegalArgumentException("Classroom ID is required");
        }

        if (dto.getUserId() == null || dto.getUserId().trim().isEmpty()) {
            throw new IllegalArgumentException("User ID is required");
        }

        ClassroomEntity classroom =
                classroomRepository.getByClassroomId(dto.getClassroomId());

        UserEntity user =
                userRepository.getByUserId(dto.getUserId());

        if (classroom == null) {
            throw new IllegalArgumentException("Classroom not found");
        }

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        // Get Topic if selected
        TopicEntity topic = null;

        if (dto.getTopicId() != null
                && !dto.getTopicId().trim().isEmpty()) {

            topic = topicRepository.getByTopicId(dto.getTopicId());

            if (topic == null
                    || !classroom.getClassroomId().equals(
                            topic.getClassroom().getClassroomId())) {
                throw new IllegalArgumentException(
                        "Invalid topic for this classroom");
            }
        }

        QuestionEntity entity = questionMapper.toEntity(dto);
        entity.setQuestionId(UUID.randomUUID().toString());
        entity.setTitle(dto.getTitle().trim());
        entity.setInstructions(dto.getInstructions().trim());

        if (dto.getQuestionType() == null || dto.getQuestionType().trim().isEmpty()) {
            throw new IllegalArgumentException("Question type is required");
        }

        try {
            entity.setQuestionType(QuestionType.valueOf(dto.getQuestionType()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid question type");
        }

        if (dto.getVisibility() != null && !dto.getVisibility().trim().isEmpty()) {
            try {
                entity.setVisibility(Visibility.valueOf(dto.getVisibility()));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid question visibility");
            }
        }

        entity.setClassroom(classroom);
        entity.setUser(user);
        entity.setTopic(topic);

        return questionRepository.saveQuestion(entity);
    }

    // Create Question With Options
    @Override
    public String createQuestionWithOptions(
            QuestionDTO dto, List<QuestionOptionEntity> options) {

        String questionId = createQuestion(dto);

        if (options != null && !options.isEmpty()) {

            QuestionEntity question =
                    questionRepository.getByQuestionId(questionId);

            for (QuestionOptionEntity option : options) {

                if (option.getOptionText() == null
                        || option.getOptionText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Option text is required");
                }

                option.setOptionId(UUID.randomUUID().toString());
                option.setOptionText(option.getOptionText().trim());
                option.setQuestion(question);

                questionOptionRepository.saveOption(option);
            }
        }

        return questionId;
    }

    // Get Question By ID
    @Override
    @Transactional(readOnly = true)
    public QuestionDTO getByQuestionId(String questionId) {

        if (questionId == null || questionId.trim().isEmpty()) {
            return null;
        }

        QuestionEntity entity =
                questionRepository.getByQuestionId(questionId);

        return questionMapper.toDTO(entity);
    }

    // Get Questions By Classroom ID
    @Override
    @Transactional(readOnly = true)
    public List<QuestionDTO> getQuestionsByClassroomId(String classroomId) {

        List<QuestionEntity> entities =
                questionRepository.getQuestionsByClassroomId(classroomId);

        List<QuestionDTO> dtos = new ArrayList<>();

        for (QuestionEntity entity : entities) {
            dtos.add(questionMapper.toDTO(entity));
        }

        return dtos;
    }

    // Get Student Questions By Classroom ID
    @Override
    @Transactional(readOnly = true)
    public List<QuestionDTO> getStudentQuestionsByClassroomId(String classroomId) {

        List<QuestionEntity> entities =
                questionRepository.getStudentQuestionsByClassroomId(classroomId);

        List<QuestionDTO> dtos = new ArrayList<>();

        for (QuestionEntity entity : entities) {
            dtos.add(questionMapper.toDTO(entity));
        }

        return dtos;
    }

    // Update Question
    @Override
    public boolean updateQuestion(QuestionDTO dto) {

        if (dto == null || dto.getQuestionId() == null
                || dto.getQuestionId().trim().isEmpty()) {
            return false;
        }

        QuestionEntity entity =
                questionRepository.getByQuestionId(dto.getQuestionId());

        if (entity == null) {
            return false;
        }

        if (dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Question title is required");
        }

        if (dto.getInstructions() == null
                || dto.getInstructions().trim().isEmpty()) {
            throw new IllegalArgumentException("Question instructions are required");
        }

        entity.setTitle(dto.getTitle().trim());
        entity.setInstructions(dto.getInstructions().trim());
        entity.setPoints(dto.getPoints());
        entity.setDueDate(dto.getDueDate());

        // Update Topic
        TopicEntity topic = null;

        if (dto.getTopicId() != null
                && !dto.getTopicId().trim().isEmpty()) {

            topic = topicRepository.getByTopicId(dto.getTopicId());

            if (topic == null
                    || !entity.getClassroom().getClassroomId().equals(
                            topic.getClassroom().getClassroomId())) {

                throw new IllegalArgumentException(
                        "Invalid topic for this classroom");
            }
        }

        entity.setTopic(topic);

        if (dto.getQuestionType() != null
                && !dto.getQuestionType().trim().isEmpty()) {
            try {
                entity.setQuestionType(QuestionType.valueOf(dto.getQuestionType()));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid question type");
            }
        }

        if (dto.getVisibility() != null
                && !dto.getVisibility().trim().isEmpty()) {
            try {
                entity.setVisibility(Visibility.valueOf(dto.getVisibility()));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid question visibility");
            }
        }

        questionRepository.updateQuestion(entity);

        return true;
    }

    // Delete Question
    @Override
    public boolean deleteQuestion(String questionId) {

        if (questionId == null || questionId.trim().isEmpty()) {
            return false;
        }

        QuestionEntity entity =
                questionRepository.getByQuestionId(questionId);

        if (entity == null) {
            return false;
        }

        questionRepository.deleteQuestion(entity);

        return true;
    }
}