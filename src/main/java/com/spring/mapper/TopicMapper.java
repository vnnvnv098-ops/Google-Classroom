
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.TopicDTO;
import com.spring.entity.TopicEntity;

@Component
public class TopicMapper {

    // Entity -> DTO
    public TopicDTO toDTO(TopicEntity entity) {

        if (entity == null) {
            return null;
        }

        TopicDTO dto = new TopicDTO();

        dto.setTopicId(entity.getTopicId());
        dto.setTopicName(entity.getTopicName());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        if (entity.getClassroom() != null) {
            dto.setClassroomId(
                entity.getClassroom().getClassroomId()
            );
        }

        return dto;
    }

    // DTO -> Entity
    public TopicEntity toEntity(TopicDTO dto) {

        if (dto == null) {
            return null;
        }

        TopicEntity entity = new TopicEntity();

        entity.setTopicId(dto.getTopicId());
        entity.setTopicName(dto.getTopicName());
        entity.setCreatedAt(dto.getCreatedAt());
        entity.setUpdatedAt(dto.getUpdatedAt());

        return entity;
    }
}
