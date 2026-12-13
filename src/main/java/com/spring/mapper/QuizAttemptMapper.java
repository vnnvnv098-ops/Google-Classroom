
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.QuizAttemptDTO;
import com.spring.entity.QuizAttemptEntity;

@Component
public class QuizAttemptMapper {

    // Entity -> DTO
    public QuizAttemptDTO toDTO(QuizAttemptEntity entity) {

        if (entity == null) {
            return null;
        }
        

        QuizAttemptDTO dto = new QuizAttemptDTO();

        dto.setAttemptId(entity.getAttemptId());
        dto.setAttemptNumber(entity.getAttemptNumber());
        
        

        if (entity.getStatus() != null) {
            dto.setStatus(entity.getStatus().name());
        }

        dto.setTotalMarks(entity.getTotalMarks());
        dto.setSubmittedAt(entity.getSubmittedAt());
        dto.setGradedAt(entity.getGradedAt());

               
        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
            dto.setStudentName(entity.getUser().getName());
        }
        
        if (entity.getQuiz() != null) {
            dto.setQuizId(entity.getQuiz().getQuizId());
        }

        return dto;
    }

    // DTO -> Entity
    public QuizAttemptEntity toEntity(QuizAttemptDTO dto) {

        if (dto == null) {
            return null;
        }

        QuizAttemptEntity entity = new QuizAttemptEntity();

        entity.setAttemptId(dto.getAttemptId());
        entity.setTotalMarks(dto.getTotalMarks());
        entity.setSubmittedAt(dto.getSubmittedAt());
        entity.setGradedAt(dto.getGradedAt());

        if (dto.getStatus() != null
                && !dto.getStatus().isEmpty()) {

            entity.setStatus(
                    QuizAttemptEntity.AttemptStatus.valueOf(
                            dto.getStatus()));
        }

        return entity;
    }
}
