
package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssignmentAttachmentDTO {

    private String attachmentId;

    private String attachmentName;

    private String attachmentType;

    private String attachmentUrl;

    private LocalDateTime createdAt;

    private String assignmentId;
}
