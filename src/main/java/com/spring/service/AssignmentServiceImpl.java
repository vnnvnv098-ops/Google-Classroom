
package com.spring.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.AssignmentDTO;
import com.spring.entity.AssignmentAttachmentEntity;
import com.spring.entity.AssignmentEntity;
import com.spring.entity.ClassroomEntity;
import com.spring.entity.TopicEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.AssignmentMapper;
import com.spring.repository.AssignmentRepository;
import com.spring.repository.ClassroomRepository;
import com.spring.repository.TopicRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final ClassroomRepository classroomRepository;
    private final UserRepository userRepository;
    private final TopicRepository topicRepository;
    private final AssignmentMapper assignmentMapper;
    private final AssignmentAttachmentService attachmentService;

    // Create Assignment
    @Override
    public String createAssignment(AssignmentDTO dto) {

        if (dto == null
                || dto.getTitle() == null
                || dto.getTitle().trim().isEmpty()
                || dto.getClassroomId() == null
                || dto.getUserId() == null) {

            throw new IllegalArgumentException("Invalid assignment data");
        }

        // Get Classroom
        ClassroomEntity classroom =
                classroomRepository.getByClassroomId(dto.getClassroomId());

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
        AssignmentEntity entity =
                assignmentMapper.toEntity(dto);

        entity.setAssignmentId(UUID.randomUUID().toString());
        entity.setTitle(dto.getTitle().trim());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(null);

        entity.setArchived(false);
        entity.setDeleted(false);

        entity.setClassroom(classroom);
        entity.setUser(user);

        // Topic is optional
        if (dto.getTopicId() != null
                && !dto.getTopicId().trim().isEmpty()) {

            TopicEntity topic =
                    topicRepository.getByTopicId(dto.getTopicId());

            if (topic == null) {
                throw new IllegalArgumentException("Topic not found");
            }

            if (!classroom.getClassroomId()
                    .equals(topic.getClassroom().getClassroomId())) {

                throw new IllegalArgumentException(
                        "Topic does not belong to this classroom");
            }

            entity.setTopic(topic);

        } else {
            entity.setTopic(null);
        }

        return assignmentRepository.saveAssignment(entity);
    }

    // Create Assignment With Attachments
    @Override
    public String createAssignmentWithAttachments(
            AssignmentDTO dto,
            List<AssignmentAttachmentEntity> attachments) {

        // Create Assignment first
        String assignmentId = createAssignment(dto);

        // Save attachments if available
        if (attachments != null && !attachments.isEmpty()) {

            attachmentService.createAssignmentAttachments(
                    assignmentId,
                    attachments);
        }

        return assignmentId;
    }

    // Get Assignment By ID
    @Override
    public AssignmentDTO getByAssignmentId(String assignmentId) {

        AssignmentEntity entity =
                assignmentRepository.getByAssignmentId(assignmentId);

        if (entity == null) {
            return null;
        }

        return assignmentMapper.toDTO(entity);
    }

    // Get Assignments By Classroom ID
    @Override
    public List<AssignmentDTO> getAssignmentsByClassroomId(
            String classroomId) {

        List<AssignmentEntity> entities =
                assignmentRepository.getAssignmentsByClassroomId(classroomId);

        List<AssignmentDTO> dtos = new ArrayList<>();

        for (AssignmentEntity entity : entities) {
            dtos.add(assignmentMapper.toDTO(entity));
        }

        return dtos;
    }

    // Update Assignment
    @Override
    public boolean updateAssignment(AssignmentDTO dto) {

        if (dto == null
                || dto.getAssignmentId() == null
                || dto.getTitle() == null
                || dto.getTitle().trim().isEmpty()) {

            return false;
        }

        AssignmentEntity entity =
                assignmentRepository.getByAssignmentId(dto.getAssignmentId());

        if (entity == null) {
            return false;
        }

        entity.setTitle(dto.getTitle().trim());
        entity.setInstruction(dto.getInstruction());
        entity.setPoints(dto.getPoints());
        entity.setDueDate(dto.getDueDate());
        entity.setUpdatedAt(LocalDateTime.now());

        // Do not change archived status here.

        // Topic is optional
        if (dto.getTopicId() != null
                && !dto.getTopicId().trim().isEmpty()) {

            TopicEntity topic =
                    topicRepository.getByTopicId(dto.getTopicId());

            if (topic == null) {
                return false;
            }

            if (!entity.getClassroom().getClassroomId()
                    .equals(topic.getClassroom().getClassroomId())) {

                return false;
            }

            entity.setTopic(topic);

        } else {
            entity.setTopic(null);
        }

        assignmentRepository.updateAssignment(entity);

        return true;
    }

    // Delete Assignment (Soft Delete)
    @Override
    public boolean deleteAssignment(String assignmentId) {

        AssignmentEntity entity =
                assignmentRepository.getByAssignmentId(assignmentId);

        if (entity == null) {
            return false;
        }

        entity.setUpdatedAt(LocalDateTime.now());

        assignmentRepository.deleteAssignment(entity);

        return true;
    }
 // Get Upcoming Assignments By Classroom ID
    @Override
    public List<AssignmentDTO> getUpcomingAssignmentsByClassroomId(
            String classroomId) {

        List<AssignmentEntity> entities =
                assignmentRepository.getUpcomingAssignmentsByClassroomId(
                        classroomId,
                        LocalDateTime.now());

        List<AssignmentDTO> dtos = new ArrayList<>();

        for (AssignmentEntity entity : entities) {
            dtos.add(assignmentMapper.toDTO(entity));
        }

        return dtos;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentDTO> getStudentAssignmentsByClassroomId(
            String classroomId) {

        List<AssignmentEntity> entities =
                assignmentRepository.getStudentAssignmentsByClassroomId(
                        classroomId);

        List<AssignmentDTO> dtos = new ArrayList<>();

        for (AssignmentEntity entity : entities) {
            dtos.add(assignmentMapper.toDTO(entity));
        }

        return dtos;
    }
}

