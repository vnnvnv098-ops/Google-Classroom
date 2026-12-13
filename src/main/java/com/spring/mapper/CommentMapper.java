
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.CommentDTO;
import com.spring.entity.CommentEntity;

@Component
public class CommentMapper {

    public CommentDTO toDTO(CommentEntity entity) {

        if (entity == null) {
            return null;
        }

        CommentDTO dto = new CommentDTO();

        dto.setCommentId(entity.getCommentId());
        dto.setContent(entity.getContent());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        if (entity.getAnnouncement() != null) {
            dto.setAnnouncementId(
                    entity.getAnnouncement().getAnnouncementId());
        }

        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
            dto.setUserName(entity.getUser().getName());
        }

        return dto;
    }
}
