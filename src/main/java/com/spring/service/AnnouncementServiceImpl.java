
package com.spring.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.AnnouncementDTO;
import com.spring.entity.AnnouncementAttachmentEntity;
import com.spring.entity.AnnouncementEntity;
import com.spring.mapper.AnnouncementMapper;
import com.spring.repository.AnnouncementAttachmentRepository;
import com.spring.repository.AnnouncementRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AnnouncementServiceImpl implements AnnouncementService {

    private final AnnouncementRepository announcementRepository;
    private final AnnouncementAttachmentRepository attachmentRepository;
    private final AnnouncementMapper announcementMapper;

    // Save Announcement
    @Override
    @Transactional
    public String saveAnnouncement(AnnouncementEntity entity) {

        return announcementRepository.saveAnnouncement(entity);
    }

    // Get Announcement By ID
    @Override
    @Transactional(readOnly = true)
    public AnnouncementDTO getByAnnouncementId(String announcementId) {

        AnnouncementEntity entity =
                announcementRepository.getByAnnouncementId(announcementId);

        return announcementMapper.toDTO(entity);
    }

    // Get Announcements By Classroom ID
    @Override
    @Transactional(readOnly = true)
    public List<AnnouncementDTO> getAnnouncementsByClassroomId(
            String classroomId) {

        List<AnnouncementEntity> announcements =
                announcementRepository
                        .getAnnouncementsByClassroomId(classroomId);

        return announcements.stream()
                .map(announcementMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Create Announcement With Attachments
    @Override
    @Transactional
    public void createAnnouncementWithAttachments(
            AnnouncementEntity announcement,
            List<AnnouncementAttachmentEntity> attachments) {

        announcementRepository.saveAnnouncement(announcement);

        if (attachments != null && !attachments.isEmpty()) {

            for (AnnouncementAttachmentEntity attachment : attachments) {

                attachment.setAnnouncement(announcement);

                attachmentRepository.saveAttachment(attachment);
            }
        }
    }

    // Update Announcement
    @Override
    @Transactional
    public boolean updateAnnouncement(AnnouncementDTO dto) {

        if (dto == null
                || dto.getAnnouncementId() == null
                || dto.getClassroomId() == null
                || dto.getUserId() == null) {
            return false;
        }

        AnnouncementEntity announcement =
                announcementRepository.getByAnnouncementId(
                        dto.getAnnouncementId());

        if (announcement == null) {
            return false;
        }

        // Check Classroom
        if (announcement.getClassroom() == null
                || !Objects.equals(
                        dto.getClassroomId(),
                        announcement.getClassroom().getClassroomId())) {
            return false;
        }

        // Check Announcement Owner
        if (announcement.getUser() == null
                || !Objects.equals(
                        dto.getUserId(),
                        announcement.getUser().getUserId())) {
            return false;
        }

        // Update editable fields using Mapper
        announcementMapper.updateEntityFromDTO(dto, announcement);

        announcement.setUpdatedAt(LocalDateTime.now());

        return true;
    }

    // Delete Attachment
    @Override
    @Transactional
    public String deleteAttachment(
            String announcementId,
            String attachmentId,
            String userId) {

        AnnouncementEntity announcement =
                announcementRepository.getByAnnouncementId(announcementId);

        if (announcement == null) {
            return null;
        }

        if (announcement.getUser() == null
                || !Objects.equals(
                        userId,
                        announcement.getUser().getUserId())) {
            return null;
        }

        AnnouncementAttachmentEntity attachment =
                attachmentRepository.getByAttachmentId(attachmentId);

        if (attachment == null) {
            return null;
        }

        if (attachment.getAnnouncement() == null
                || !Objects.equals(
                        announcementId,
                        attachment.getAnnouncement().getAnnouncementId())) {
            return null;
        }

        String filePath = attachment.getFilePath();

        attachmentRepository.deleteAttachment(attachment);

        return filePath;
    }

    // Add New Attachments
    @Override
    @Transactional
    public void addAnnouncementAttachments(
            String announcementId,
            List<AnnouncementAttachmentEntity> attachments) {

        if (attachments == null || attachments.isEmpty()) {
            return;
        }

        AnnouncementEntity announcement =
                announcementRepository.getByAnnouncementId(announcementId);

        if (announcement == null) {
            throw new IllegalArgumentException(
                    "Announcement not found.");
        }

        for (AnnouncementAttachmentEntity attachment : attachments) {

            attachment.setAnnouncement(announcement);

            attachmentRepository.saveAttachment(attachment);
        }
    }

    // Get Attachment By ID
    @Override
    @Transactional(readOnly = true)
    public AnnouncementAttachmentEntity getAttachmentById(
            String attachmentId) {

        return attachmentRepository.getByAttachmentId(attachmentId);
    }

    // Delete Announcement
    @Override
    @Transactional
    public List<String> deleteAnnouncement(
            String announcementId,
            String classroomId,
            String userId) {

        AnnouncementEntity announcement =
                announcementRepository.getByAnnouncementId(announcementId);

        if (announcement == null) {
            return null;
        }

        // Check Classroom
        if (announcement.getClassroom() == null
                || !Objects.equals(
                        classroomId,
                        announcement.getClassroom().getClassroomId())) {
            return null;
        }

        // Check Announcement Owner
        if (announcement.getUser() == null
                || !Objects.equals(
                        userId,
                        announcement.getUser().getUserId())) {
            return null;
        }

        // Get all attachments
        List<AnnouncementAttachmentEntity> attachments =
                attachmentRepository.getAttachmentsByAnnouncementId(
                        announcementId);

        List<String> filePaths = new ArrayList<>();

        // Delete Attachment Records
        for (AnnouncementAttachmentEntity attachment : attachments) {

            filePaths.add(attachment.getFilePath());

            attachmentRepository.deleteAttachment(attachment);
        }

        // Delete Announcement
        announcementRepository.deleteAnnouncement(announcement);

        return filePaths;
    }
}
