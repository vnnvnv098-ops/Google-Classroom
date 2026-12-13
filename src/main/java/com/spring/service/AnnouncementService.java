
package com.spring.service;

import java.util.List;

import com.spring.dto.AnnouncementDTO;
import com.spring.entity.AnnouncementAttachmentEntity;
import com.spring.entity.AnnouncementEntity;

public interface AnnouncementService {

    // Create Announcement
    public String saveAnnouncement(AnnouncementEntity entity);

    // Get Announcement By ID
    public AnnouncementDTO getByAnnouncementId(
            String announcementId);

    // Get Announcements By Classroom ID
    public List<AnnouncementDTO> getAnnouncementsByClassroomId(
            String classroomId);

    // Create Announcement With Attachments
    public void createAnnouncementWithAttachments(
            AnnouncementEntity announcement,
            List<AnnouncementAttachmentEntity> attachments);

    // Update Announcement
    public boolean updateAnnouncement(
            AnnouncementDTO dto);

    // Delete Announcement
    public List<String> deleteAnnouncement(
            String announcementId,
            String classroomId,
            String userId);

    // Delete Attachment
    public String deleteAttachment(
            String announcementId,
            String attachmentId,
            String userId);

    // Add New Attachments
    public void addAnnouncementAttachments(
            String announcementId,
            List<AnnouncementAttachmentEntity> attachments);

    // Get Attachment By ID
    public AnnouncementAttachmentEntity getAttachmentById(
            String attachmentId);
}
