
package com.spring.mapper;

import com.spring.dto.ClassInvitationDTO;
import com.spring.entity.ClassInvitationEntity;

public class ClassInvitationMapper {

    public static ClassInvitationDTO toDTO(
            ClassInvitationEntity entity) {

        if (entity == null) {
            return null;
        }

        ClassInvitationDTO dto = new ClassInvitationDTO();

        dto.setInvitationId(entity.getInvitationId());
        dto.setInvitedEmail(entity.getInvitedEmail());
        dto.setInvitationRole(entity.getInvitationRole());
        dto.setInvitationCode(entity.getInvitationCode());
        dto.setStatus(entity.getStatus());

        dto.setCreatedAt(entity.getCreatedAt());
        dto.setExpiresAt(entity.getExpiresAt());

        if (entity.getClassroom() != null) {
            dto.setClassroomId(
                    entity.getClassroom().getClassroomId());

            dto.setClassroomName(
                    entity.getClassroom().getName());
        }

        if (entity.getUser() != null) {
            dto.setInviterId(
                    entity.getUser().getUserId());

            dto.setInviterName(
                    entity.getUser().getName());
        }

        return dto;
    }
}
