package com.spring.mapper;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.spring.dto.PeopleDTO;
import com.spring.entity.ClassMemberEntity;

@Component
public class PeopleMapper {

    // Entity to DTO
    public PeopleDTO toDTO(ClassMemberEntity entity) {

        if (entity == null) {
            return null;
        }

        PeopleDTO dto = new PeopleDTO();

        dto.setMemberRole(entity.getMemberRole());

        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
            dto.setName(entity.getUser().getName());
        }

        return dto;
    }

    // Entity List to DTO List
    public List<PeopleDTO> toDTOList(
            List<ClassMemberEntity> entities) {

        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }

        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}