
package com.spring.mapper;

import com.spring.dto.GradeDTO;
import com.spring.entity.GradeEntity;

public class GradeMapper {

    public static GradeDTO toDTO(GradeEntity entity) {

        if (entity == null) {
            return null;
        }

        GradeDTO dto = new GradeDTO();

        dto.setGradeId(entity.getGradeId());
        dto.setPoints(entity.getPoints());
        dto.setFeedback(entity.getFeedback());
        dto.setReturned(entity.isReturned());
        dto.setReturnedAt(entity.getReturnedAt());
        dto.setGradedAt(entity.getGradedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        dto.setTeacherId(entity.getUser().getUserId());
        dto.setSubmissionId(entity.getSubmission().getSubmissionId());

        return dto;
    }
}
