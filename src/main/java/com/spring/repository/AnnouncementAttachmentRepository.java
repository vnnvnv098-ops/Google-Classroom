
package com.spring.repository;

import java.util.List;

import com.spring.entity.AnnouncementAttachmentEntity;

public interface AnnouncementAttachmentRepository {

    public String saveAttachment(AnnouncementAttachmentEntity entity);

    public AnnouncementAttachmentEntity getByAttachmentId(
            String attachmentId);

    public List<AnnouncementAttachmentEntity> getAttachmentsByAnnouncementId(
            String announcementId);
    
    public void deleteAttachment(
            AnnouncementAttachmentEntity entity);
}
