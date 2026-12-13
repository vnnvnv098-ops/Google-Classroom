
package com.spring.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.QuizDTO;
import com.spring.entity.ClassroomEntity;
import com.spring.entity.QuizEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.QuizMapper;
import com.spring.repository.ClassroomRepository;
import com.spring.repository.QuizRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class QuizServiceImpl implements QuizService {

    private final QuizRepository quizRepository;
    private final ClassroomRepository classroomRepository;
    private final UserRepository userRepository;
    private final QuizMapper quizMapper;

    // Create Quiz
    @Override
    public String createQuiz(QuizDTO dto) {

        if (dto == null
                || dto.getTitle() == null
                || dto.getTitle().trim().isEmpty()
                || dto.getClassroomId() == null
                || dto.getUserId() == null) {

            throw new IllegalArgumentException("Invalid quiz data");
        }

        // Get Classroom
        ClassroomEntity classroom =
                classroomRepository.getByClassroomId(
                        dto.getClassroomId());

        if (classroom == null) {
            throw new IllegalArgumentException("Classroom not found");
        }

        // Get User
        UserEntity user =
                userRepository.getByUserId(dto.getUserId());

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        // Convert DTO to Entity
        QuizEntity entity =
                quizMapper.toEntity(dto);

        entity.setQuizId(UUID.randomUUID().toString());
        entity.setTitle(dto.getTitle().trim());

        entity.setArchived(false);
        entity.setDeleted(false);

        entity.setClassroom(classroom);
        entity.setUser(user);

        return quizRepository.saveQuiz(entity);
    }

    // Get Quiz By ID
    @Override
    @Transactional(readOnly = true)
    public QuizDTO getByQuizId(String quizId) {

        QuizEntity entity =
                quizRepository.getByQuizId(quizId);

        if (entity == null) {
            return null;
        }

        return quizMapper.toDTO(entity);
    }

    // Get Quizzes By Classroom ID
    @Override
    @Transactional(readOnly = true)
    public List<QuizDTO> getQuizzesByClassroomId(
            String classroomId) {

        List<QuizEntity> entities =
                quizRepository.getQuizzesByClassroomId(
                        classroomId);

        List<QuizDTO> dtos = new ArrayList<>();

        for (QuizEntity entity : entities) {
            dtos.add(quizMapper.toDTO(entity));
        }

        return dtos;
    }

    // Update Quiz
    @Override
    public boolean updateQuiz(QuizDTO dto) {

        if (dto == null
                || dto.getQuizId() == null
                || dto.getTitle() == null
                || dto.getTitle().trim().isEmpty()) {

            return false;
        }

        QuizEntity entity =
                quizRepository.getByQuizId(dto.getQuizId());

        if (entity == null) {
            return false;
        }
        
        if (dto.getTimeLimitMinutes() != null
                && dto.getTimeLimitMinutes() < 0) {
            return false;
        }

        entity.setTitle(dto.getTitle().trim());
        entity.setInstructions(dto.getInstructions());
        entity.setDueDate(dto.getDueDate());
        entity.setTimeLimitMinutes(dto.getTimeLimitMinutes());

        // Do not change archived status here.

        quizRepository.updateQuiz(entity);

        return true;
    }

 // Delete Quiz (Soft Delete)
    @Override
    public boolean deleteQuiz(String quizId) {

        QuizEntity entity =
                quizRepository.getByQuizId(quizId);

        if (entity == null) {
            return false;
        }

        quizRepository.deleteQuiz(entity);

        return true;
    }
    // Get Student Quizzes By Classroom ID
    @Override
    @Transactional(readOnly = true)
    public List<QuizDTO> getStudentQuizzesByClassroomId(
            String classroomId) {

        List<QuizEntity> entities =
                quizRepository.getStudentQuizzesByClassroomId(
                        classroomId);

        List<QuizDTO> dtos = new ArrayList<>();

        for (QuizEntity entity : entities) {
            dtos.add(quizMapper.toDTO(entity));
        }

        return dtos;
    }

    // Get Available Quizzes By Classroom ID
    @Override
    @Transactional(readOnly = true)
    public List<QuizDTO> getAvailableQuizzesByClassroomId(
            String classroomId) {

        List<QuizEntity> entities =
                quizRepository.getAvailableQuizzesByClassroomId(
                        classroomId,
                        LocalDateTime.now());

        List<QuizDTO> dtos = new ArrayList<>();

        for (QuizEntity entity : entities) {
            dtos.add(quizMapper.toDTO(entity));
        }

        return dtos;
    }
 // Update Quiz Total Points
    @Override
    public boolean updateTotalPoints(
            String quizId, BigDecimal totalPoints) {

        if (quizId == null
                || totalPoints == null
                || totalPoints.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        QuizEntity entity =
                quizRepository.getByQuizId(quizId);

        if (entity == null) {
            return false;
        }

        entity.setTotalPoints(totalPoints);

        quizRepository.updateQuiz(entity);

        return true;
    }
}
