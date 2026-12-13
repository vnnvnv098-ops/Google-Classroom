
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.AnnouncementAttachmentEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class AnnouncementAttachmentImpl
        implements AnnouncementAttachmentRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveAttachment(AnnouncementAttachmentEntity entity) {

        getSession().save(entity);

        return entity.getAttachmentId();
    }

    @Override
    public AnnouncementAttachmentEntity getByAttachmentId(String attachmentId) {

        return getSession()
                .createQuery(
                    "select a from AnnouncementAttachmentEntity a "
                  + "join fetch a.announcement "
                  + "where a.attachmentId = :attachmentId",
                    AnnouncementAttachmentEntity.class)
                .setParameter("attachmentId", attachmentId)
                .uniqueResult();
    }

    @Override
    public List<AnnouncementAttachmentEntity> getAttachmentsByAnnouncementId(
            String announcementId) {

        return getSession()
                .createQuery(
                        "from AnnouncementAttachmentEntity a "
                      + "where a.announcement.announcementId = :announcementId "
                      + "order by a.uploadedAt ASC",
                        AnnouncementAttachmentEntity.class)
                .setParameter("announcementId", announcementId)
                .getResultList();
    }
    @Override
    public void deleteAttachment(
            AnnouncementAttachmentEntity entity) {

        getSession().delete(entity);
    }
}
