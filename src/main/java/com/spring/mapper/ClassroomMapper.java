package com.spring.mapper;

import com.spring.dto.ClassroomDTO;
import com.spring.entity.ClassroomEntity;

public class ClassroomMapper {

    public static ClassroomDTO toDTO(ClassroomEntity entity) {

        if (entity == null) {
            return null;
        }

        ClassroomDTO dto = new ClassroomDTO();

        dto.setClassroomId(entity.getClassroomId());
        dto.setName(entity.getName());
        dto.setSection(entity.getSection());
        dto.setSubject(entity.getSubject());
        dto.setRoom(entity.getRoom());
        dto.setDescription(entity.getDescription());
        dto.setClassCode(entity.getClassCode());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setArchived(entity.isArchived());

        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
        }

        return dto;
    }
}