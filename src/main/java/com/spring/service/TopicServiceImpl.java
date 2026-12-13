
package com.spring.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.TopicDTO;
import com.spring.entity.ClassroomEntity;
import com.spring.entity.TopicEntity;
import com.spring.mapper.TopicMapper;
import com.spring.repository.ClassroomRepository;
import com.spring.repository.TopicRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class TopicServiceImpl implements TopicService {

    private final TopicRepository topicRepository;
    private final ClassroomRepository classroomRepository;
    private final TopicMapper topicMapper;

    @Override
    public String createTopic(TopicDTO dto) {

        if (dto == null || dto.getTopicName() == null
                || dto.getTopicName().trim().isEmpty()
                || dto.getClassroomId() == null) {
            throw new IllegalArgumentException("Invalid topic data");
        }

        ClassroomEntity classroom =
                classroomRepository.getByClassroomId(dto.getClassroomId());

        if (classroom == null) {
            throw new IllegalArgumentException("Classroom not found");
        }

        TopicEntity entity = topicMapper.toEntity(dto);

        entity.setTopicId(UUID.randomUUID().toString());
        entity.setTopicName(dto.getTopicName().trim());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setClassroom(classroom);

        return topicRepository.saveTopic(entity);
    }

    @Override
    public TopicDTO getByTopicId(String topicId) {

        TopicEntity entity = topicRepository.getByTopicId(topicId);

        return topicMapper.toDTO(entity);
    }

    @Override
    public List<TopicDTO> getTopicsByClassroomId(String classroomId) {

        List<TopicEntity> entities =
                topicRepository.getTopicsByClassroomId(classroomId);

        List<TopicDTO> dtos = new ArrayList<>();

        for (TopicEntity entity : entities) {
            dtos.add(topicMapper.toDTO(entity));
        }

        return dtos;
    }

    @Override
    public boolean updateTopic(TopicDTO dto) {

        if (dto == null || dto.getTopicId() == null
                || dto.getTopicName() == null
                || dto.getTopicName().trim().isEmpty()) {
            return false;
        }

        TopicEntity entity =
                topicRepository.getByTopicId(dto.getTopicId());

        if (entity == null) {
            return false;
        }

        entity.setTopicName(dto.getTopicName().trim());
        entity.setUpdatedAt(LocalDateTime.now());

        return true;
    }

    @Override
    public boolean deleteTopic(String topicId) {

        TopicEntity entity = topicRepository.getByTopicId(topicId);

        if (entity == null) {
            return false;
        }

        topicRepository.deleteTopic(entity);

        return true;
    }
}
