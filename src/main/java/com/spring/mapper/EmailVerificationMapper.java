
package com.spring.mapper;

import com.spring.dto.EmailVerificationDTO;
import com.spring.entity.EmailVerificationEntity;

public class EmailVerificationMapper {

    public static EmailVerificationEntity toEmailVerificationEntity(
            EmailVerificationDTO dto) {

        EmailVerificationEntity entity =
                new EmailVerificationEntity();

        entity.setVerificationId(dto.getVerificationId());
        entity.setPurpose(dto.getPurpose());
        entity.setExpiresAt(dto.getExpiresAt());
        entity.setUsed(dto.isUsed());

        return entity;
    }

    public static EmailVerificationDTO toEmailVerificationDTO(
            EmailVerificationEntity entity) {

        EmailVerificationDTO dto = new EmailVerificationDTO();

        dto.setVerificationId(entity.getVerificationId());
        dto.setPurpose(entity.getPurpose());
        dto.setExpiresAt(entity.getExpiresAt());
        dto.setUsed(entity.isUsed());

        // Existing User Verification
        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
        }

        // Pending Registration Verification
        if (entity.getPendingRegistration() != null) {
            dto.setPendingId(
                    entity.getPendingRegistration().getPendingId());
        }

        return dto;
    }
}