
package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubmissionAttachmentDTO {

    private String attachmentId;

    private String fileName;

    private String filePath;

    private LocalDateTime uploadAt;
}
