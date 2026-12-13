
package com.spring.repository;

import java.util.List;

import com.spring.entity.MaterialAttachmentEntity;

public interface MaterialAttachmentRepository {

    Integer saveAttachment(MaterialAttachmentEntity attachment);

    MaterialAttachmentEntity getByAttachmentId(String attachmentId);

    List<MaterialAttachmentEntity> getByMaterialId(String materialId);

    Integer deleteAttachment(String attachmentId);

    Integer deleteByMaterialId(String materialId);
}
