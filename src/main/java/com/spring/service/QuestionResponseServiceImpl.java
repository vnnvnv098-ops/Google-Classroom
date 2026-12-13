
package com.spring.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.QuestionResponseDTO;
import com.spring.entity.QuestionEntity;
import com.spring.entity.QuestionOptionEntity;
import com.spring.entity.QuestionResponseEntity;
import com.spring.entity.QuestionResponseEntity.ResponseStatus;
import com.spring.entity.UserEntity;
import com.spring.mapper.QuestionResponseMapper;
import com.spring.repository.QuestionOptionRepository;
import com.spring.repository.QuestionRepository;
import com.spring.repository.QuestionResponseRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class QuestionResponseServiceImpl implements QuestionResponseService {

    private final QuestionResponseRepository questionResponseRepository;
    private final QuestionRepository questionRepository;
    private final QuestionOptionRepository questionOptionRepository;
    private final UserRepository userRepository;
    private final QuestionResponseMapper questionResponseMapper;

    // Create Response
    @Override
    public String createResponse(QuestionResponseDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException("Response information is required");
        }

        if (dto.getUserId() == null || dto.getUserId().trim().isEmpty()) {
            throw new IllegalArgumentException("User ID is required");
        }

        UserEntity user = userRepository.getByUserId(dto.getUserId());

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        QuestionEntity question = null;

        if (dto.getQuestionId() != null && !dto.getQuestionId().trim().isEmpty()) {
            question = questionRepository.getByQuestionId(dto.getQuestionId());

            if (question == null) {
                throw new IllegalArgumentException("Question not found");
            }
        }

        QuestionOptionEntity option = null;

        if (dto.getOptionId() != null && !dto.getOptionId().trim().isEmpty()) {
            option = questionOptionRepository.getByOptionId(dto.getOptionId());

            if (option == null) {
                throw new IllegalArgumentException("Question option not found");
            }

            if (question == null
                    || !option.getQuestion().getQuestionId()
                            .equals(question.getQuestionId())) {
                throw new IllegalArgumentException(
                        "Selected option does not belong to this question");
            }
        }

        QuestionResponseEntity entity = questionResponseMapper.toEntity(dto);

        entity.setResponseId(UUID.randomUUID().toString());
        entity.setQuestion(question);
        entity.setUser(user);
        entity.setQuestionOption(option);

        if (entity.getStatus() == null) {
            entity.setStatus(ResponseStatus.DRAFT);
        }

        return questionResponseRepository.saveResponse(entity);
    }


 // Student Submit Response with Auto Grading
 @Override
 public String submitStudentResponse(QuestionResponseDTO dto) {

     if (dto == null) {
         throw new IllegalArgumentException("Response information is required");
     }

     if (dto.getQuestionId() == null || dto.getQuestionId().trim().isEmpty()) {
         throw new IllegalArgumentException("Question ID is required");
     }

     if (dto.getUserId() == null || dto.getUserId().trim().isEmpty()) {
         throw new IllegalArgumentException("User ID is required");
     }

     // 1. Get Question
     QuestionEntity question =
             questionRepository.getByQuestionId(dto.getQuestionId());

     if (question == null) {
         throw new IllegalArgumentException("Question not found");
     }

     // 2. Get Student
     UserEntity user = userRepository.getByUserId(dto.getUserId());

     if (user == null) {
         throw new IllegalArgumentException("User not found");
     }

     // 3. Find existing response
     QuestionResponseEntity entity =
             questionResponseRepository.getByQuestionIdAndUserId(
                     dto.getQuestionId(), dto.getUserId());

     // 4. Check submission lock
     if (entity != null) {

         ResponseStatus status = entity.getStatus();

         // Multiple Choice: Lock immediately after submission
         if (question.getQuestionType()
                 == QuestionEntity.QuestionType.MULTIPLE_CHOICE
                 && status != null
                 && status != ResponseStatus.DRAFT) {

             throw new IllegalStateException(
                     "You have already submitted this answer. "
                     + "Multiple Choice answers cannot be changed.");
         }

         // Short Answer: Lock only after teacher returns it
         if (question.getQuestionType()
                 == QuestionEntity.QuestionType.SHORT_ANSWER
                 && status == ResponseStatus.RETURNED) {

             throw new IllegalStateException(
                     "Your answer has been returned by the teacher. "
                     + "You cannot change it anymore.");
         }
     }

     boolean isNewResponse = (entity == null);

     if (isNewResponse) {
         entity = new QuestionResponseEntity();
         entity.setResponseId(UUID.randomUUID().toString());
         entity.setQuestion(question);
         entity.setUser(user);
     }

     // 5. Validate answer based on question type
     QuestionOptionEntity selectedOption = null;

     if (question.getQuestionType()
             == QuestionEntity.QuestionType.MULTIPLE_CHOICE) {

         if (dto.getOptionId() == null
                 || dto.getOptionId().trim().isEmpty()) {
             throw new IllegalArgumentException("Please select an option");
         }

         selectedOption =
                 questionOptionRepository.getByOptionId(dto.getOptionId());

         if (selectedOption == null) {
             throw new IllegalArgumentException("Question option not found");
         }

         if (selectedOption.getQuestion() == null
                 || !question.getQuestionId().equals(
                         selectedOption.getQuestion().getQuestionId())) {
             throw new IllegalArgumentException(
                     "Selected option does not belong to this question");
         }

     } else if (question.getQuestionType()
             == QuestionEntity.QuestionType.SHORT_ANSWER) {

         if (dto.getAnswerText() == null
                 || dto.getAnswerText().trim().isEmpty()) {
             throw new IllegalArgumentException("Please enter your answer");
         }

     } else {
         throw new IllegalArgumentException("Invalid question type");
     }

     // 6. Save student's answer
     if (question.getQuestionType()
             == QuestionEntity.QuestionType.MULTIPLE_CHOICE) {

         entity.setAnswerText(null);
         entity.setQuestionOption(selectedOption);

         // Automatic grading
         BigDecimal totalPoints = question.getPoints() != null
                 ? question.getPoints()
                 : BigDecimal.ZERO;

         if (selectedOption.isCorrect()) {
             entity.setMarks(totalPoints);
         } else {
             entity.setMarks(BigDecimal.ZERO);
         }

         entity.setFeedback(null);

     } else {

         entity.setAnswerText(dto.getAnswerText().trim());
         entity.setQuestionOption(null);

         // Short Answer requires teacher grading
         // Reset previous grading when student resubmits
         entity.setMarks(null);
         entity.setFeedback(null);
     }

     // 7. Set submission information
     entity.setStatus(ResponseStatus.SUBMITTED);
     entity.setSubmittedAt(LocalDateTime.now());
     entity.setReturnedAt(null);

     // 8. Save response
     if (isNewResponse) {
         return questionResponseRepository.saveResponse(entity);
     } else {
         questionResponseRepository.updateResponse(entity);
         return entity.getResponseId();
     }
 }

    // Get Response By ID
    @Override
    @Transactional(readOnly = true)
    public QuestionResponseDTO getByResponseId(String responseId) {

        if (responseId == null || responseId.trim().isEmpty()) {
            return null;
        }

        QuestionResponseEntity entity =
                questionResponseRepository.getByResponseId(responseId);

        return questionResponseMapper.toDTO(entity);
    }

    // Get Responses By Question ID
    @Override
    @Transactional(readOnly = true)
    public List<QuestionResponseDTO> getResponsesByQuestionId(String questionId) {

        List<QuestionResponseEntity> entities =
                questionResponseRepository.getResponsesByQuestionId(questionId);

        List<QuestionResponseDTO> dtos = new ArrayList<>();

        for (QuestionResponseEntity entity : entities) {
            dtos.add(questionResponseMapper.toDTO(entity));
        }

        return dtos;
    }

    // Get Responses By User ID
    @Override
    @Transactional(readOnly = true)
    public List<QuestionResponseDTO> getResponsesByUserId(String userId) {

        List<QuestionResponseEntity> entities =
                questionResponseRepository.getResponsesByUserId(userId);

        List<QuestionResponseDTO> dtos = new ArrayList<>();

        for (QuestionResponseEntity entity : entities) {
            dtos.add(questionResponseMapper.toDTO(entity));
        }

        return dtos;
    }

    // Get Response By Question ID And User ID
    @Override
    @Transactional(readOnly = true)
    public QuestionResponseDTO getByQuestionIdAndUserId(
            String questionId, String userId) {

        if (questionId == null || userId == null) {
            return null;
        }

        QuestionResponseEntity entity =
                questionResponseRepository.getByQuestionIdAndUserId(
                        questionId, userId);

        return questionResponseMapper.toDTO(entity);
    }

    // Update Response
    @Override
    public boolean updateResponse(QuestionResponseDTO dto) {

        if (dto == null || dto.getResponseId() == null
                || dto.getResponseId().trim().isEmpty()) {
            return false;
        }

        QuestionResponseEntity entity =
                questionResponseRepository.getByResponseId(dto.getResponseId());

        if (entity == null) {
            return false;
        }

        entity.setAnswerText(dto.getAnswerText());
        entity.setMarks(dto.getMarks());
        entity.setFeedback(dto.getFeedback());

        if (dto.getStatus() != null && !dto.getStatus().trim().isEmpty()) {
            try {
                entity.setStatus(ResponseStatus.valueOf(dto.getStatus()));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid response status");
            }
        }

        if (dto.getOptionId() != null && !dto.getOptionId().trim().isEmpty()) {

            QuestionOptionEntity option =
                    questionOptionRepository.getByOptionId(dto.getOptionId());

            if (option == null) {
                throw new IllegalArgumentException("Question option not found");
            }

            if (entity.getQuestion() == null
                    || !option.getQuestion().getQuestionId()
                            .equals(entity.getQuestion().getQuestionId())) {
                throw new IllegalArgumentException(
                        "Selected option does not belong to this question");
            }

            entity.setQuestionOption(option);
        }

        entity.setSubmittedAt(dto.getSubmittedAt());
        entity.setReturnedAt(dto.getReturnedAt());

        questionResponseRepository.updateResponse(entity);

        return true;
    }

    // Delete Response
    @Override
    public boolean deleteResponse(String responseId) {

        if (responseId == null || responseId.trim().isEmpty()) {
            return false;
        }

        QuestionResponseEntity entity =
                questionResponseRepository.getByResponseId(responseId);

        if (entity == null) {
            return false;
        }

        questionResponseRepository.deleteResponse(entity);

        return true;
    }
 // Get Responses By Classroom ID And Status
    @Override
    @Transactional(readOnly = true)
    public List<QuestionResponseDTO> getResponsesByClassroomIdAndStatus(
            String classroomId, ResponseStatus status) {

        if (classroomId == null || classroomId.trim().isEmpty()
                || status == null) {
            return new ArrayList<>();
        }

        List<QuestionResponseEntity> entities =
                questionResponseRepository.getResponsesByClassroomIdAndStatus(
                        classroomId, status);

        List<QuestionResponseDTO> dtos = new ArrayList<>();

        for (QuestionResponseEntity entity : entities) {
            dtos.add(questionResponseMapper.toDTO(entity));
        }

        return dtos;
    }
}
