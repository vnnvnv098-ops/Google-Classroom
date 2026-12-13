
package com.spring.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MaterialDTO {

    private String materialId;

    private String title;

    private String description;

    private String classroomId;

    private String topicId;

    private String userId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private List<MaterialAttachmentDTO> attachments = new ArrayList<>();

    // Attachment IDs that the user wants to remove during update
    private List<String> removeAttachmentIds = new ArrayList<>();
}
