
package com.spring.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.CommentDTO;
import com.spring.entity.AnnouncementEntity;
import com.spring.entity.CommentEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.CommentMapper;
import com.spring.repository.AnnouncementRepository;
import com.spring.repository.CommentRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;

    private final AnnouncementRepository announcementRepository;

    private final CommentMapper commentMapper;

    @Override
    @Transactional
    public String createComment(CommentDTO dto) {

        if (dto == null
                || dto.getContent() == null
                || dto.getContent().trim().isEmpty()
                || dto.getAnnouncementId() == null
                || dto.getUserId() == null) {
            throw new IllegalArgumentException("Invalid comment data");
        }

        AnnouncementEntity announcement =
                announcementRepository.getByAnnouncementId(
                        dto.getAnnouncementId());

        if (announcement == null) {
            throw new IllegalArgumentException("Announcement not found");
        }

        CommentEntity entity = new CommentEntity();

        entity.setCommentId(UUID.randomUUID().toString());
        entity.setContent(dto.getContent().trim());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setAnnouncement(announcement);

        UserEntity user = new UserEntity();
        user.setUserId(dto.getUserId());

        entity.setUser(user);

        return commentRepository.saveComment(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public CommentDTO getByCommentId(String commentId) {

        CommentEntity entity =
                commentRepository.getByCommentId(commentId);

        return commentMapper.toDTO(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDTO> getCommentsByAnnouncementId(
            String announcementId) {

        List<CommentEntity> entities =
                commentRepository.getCommentsByAnnouncementId(
                        announcementId);

        return entities.stream()
                .map(commentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public boolean updateComment(CommentDTO dto) {

        if (dto == null
                || dto.getCommentId() == null
                || dto.getUserId() == null
                || dto.getContent() == null
                || dto.getContent().trim().isEmpty()) {
            return false;
        }

        CommentEntity entity =
                commentRepository.getByCommentId(dto.getCommentId());

        if (entity == null) {
            return false;
        }

        if (!entity.getUser().getUserId().equals(dto.getUserId())) {
            return false;
        }

        entity.setContent(dto.getContent().trim());
        entity.setUpdatedAt(LocalDateTime.now());

        return true;
    }

    @Override
    @Transactional
    public boolean deleteComment(String commentId, String userId) {

        if (commentId == null || userId == null) {
            return false;
        }

        CommentEntity entity =
                commentRepository.getByCommentId(commentId);

        if (entity == null) {
            return false;
        }

        if (!entity.getUser().getUserId().equals(userId)) {
            return false;
        }

        commentRepository.deleteComment(entity);

        return true;
    }
}
