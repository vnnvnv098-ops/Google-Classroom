
package com.spring.repository;

import java.util.List;

import com.spring.entity.AnnouncementEntity;

public interface AnnouncementRepository {

    public String saveAnnouncement(AnnouncementEntity entity);

    public AnnouncementEntity getByAnnouncementId(
            String announcementId);

    public List<AnnouncementEntity> getAnnouncementsByClassroomId(
            String classroomId);
    public void deleteAnnouncement(AnnouncementEntity entity);
}
