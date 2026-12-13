
package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnnouncementAttachmentDTO {

    private String attachmentId;

    private String fileName;

    private String filePath;

    private String fileType;

    private Long fileSize;

    private LocalDateTime uploadedAt;
}
