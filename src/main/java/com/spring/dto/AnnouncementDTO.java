
package com.spring.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnnouncementDTO {

    private String announcementId;

    private String title;

    private String content;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String classroomId;

    private String userId;

    private String userName;

    private List<AnnouncementAttachmentDTO> attachments;
    
    private List<CommentDTO> comments;
    
    // Date display fields
    private String createdAtDisplay;

    private String updatedAtDisplay;
}
