
package com.spring.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.entity.AnnouncementAttachmentEntity;
import com.spring.repository.AnnouncementAttachmentRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AnnouncementAttachmentServiceImpl
        implements AnnouncementAttachmentService {

    private final AnnouncementAttachmentRepository attachmentRepository;

    @Override
    @Transactional
    public String saveAttachment(AnnouncementAttachmentEntity entity) {

        return attachmentRepository.saveAttachment(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public AnnouncementAttachmentEntity getByAttachmentId(
            String attachmentId) {

        return attachmentRepository.getByAttachmentId(attachmentId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnnouncementAttachmentEntity> getAttachmentsByAnnouncementId(
            String announcementId) {

        return attachmentRepository
                .getAttachmentsByAnnouncementId(announcementId);
    }
}
