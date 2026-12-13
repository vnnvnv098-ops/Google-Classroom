
package com.spring.service;

import java.util.List;

import com.spring.dto.CommentDTO;

public interface CommentService {

    public String createComment(CommentDTO dto);

    public CommentDTO getByCommentId(String commentId);

    public List<CommentDTO> getCommentsByAnnouncementId(
            String announcementId);

    public boolean updateComment(CommentDTO dto);

    public boolean deleteComment(
            String commentId,
            String userId);
}
