
package com.spring.service;

import java.util.List;

import com.spring.entity.AnnouncementAttachmentEntity;

public interface AnnouncementAttachmentService {

    public String saveAttachment(AnnouncementAttachmentEntity entity);

    public AnnouncementAttachmentEntity getByAttachmentId(
            String attachmentId);

    public List<AnnouncementAttachmentEntity> getAttachmentsByAnnouncementId(
            String announcementId);
}
