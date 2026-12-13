package com.spring.mapper;

import com.spring.dto.ClassMemberDTO;
import com.spring.entity.ClassMemberEntity;

public class ClassMemberMapper {

    public static ClassMemberDTO toDTO(ClassMemberEntity entity) {

        if (entity == null) {
            return null;
        }

        ClassMemberDTO dto = new ClassMemberDTO();

        dto.setMemberId(entity.getMemberId());
        dto.setMemberRole(entity.getMemberRole());
        dto.setJoinedAt(entity.getJoinedAt());
        dto.setStatus(entity.getStatus());

        if (entity.getClassroom() != null) {
            dto.setClassroomId(
                    entity.getClassroom().getClassroomId());
        }

        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
            dto.setUserName(entity.getUser().getName());
        }

        return dto;
    }
}