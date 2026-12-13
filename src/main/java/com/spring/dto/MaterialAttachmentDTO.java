
package com.spring.dto;

import org.springframework.web.multipart.MultipartFile;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MaterialAttachmentDTO {

    private String attachmentId;

    private String attachmentType;

    private String attachmentName;

    private String attachmentUrl;

    private MultipartFile file;
}
