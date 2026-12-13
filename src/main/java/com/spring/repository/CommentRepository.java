
package com.spring.repository;

import java.util.List;

import com.spring.entity.CommentEntity;

public interface CommentRepository {

    public String saveComment(CommentEntity entity);

    public CommentEntity getByCommentId(String commentId);

    public List<CommentEntity> getCommentsByAnnouncementId(
            String announcementId);

    public void deleteComment(CommentEntity entity);
}
