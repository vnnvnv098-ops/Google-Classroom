
package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentDTO {

    private String commentId;

    private String content;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String announcementId;

    private String userId;

    private String userName;
}
