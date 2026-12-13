
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.AnnouncementEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class AnnouncementRepositoryImpl implements AnnouncementRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveAnnouncement(AnnouncementEntity entity) {

        getSession().save(entity);

        return entity.getAnnouncementId();
    }

    @Override
    public AnnouncementEntity getByAnnouncementId(String announcementId) {

        return getSession()
                .createQuery(
                    "select a from AnnouncementEntity a "
                  + "join fetch a.classroom "
                  + "join fetch a.user "
                  + "where a.announcementId = :announcementId",
                    AnnouncementEntity.class)
                .setParameter("announcementId", announcementId)
                .uniqueResult();
    }


@Override
public List<AnnouncementEntity> getAnnouncementsByClassroomId(
        String classroomId) {

    return getSession()
            .createQuery(
                    "select distinct a from AnnouncementEntity a "
                  + "join fetch a.user "
                  + "left join fetch a.attachments "
                  + "where a.classroom.classroomId = :classroomId "
                  + "order by a.createdAt DESC",
                    AnnouncementEntity.class)
            .setParameter("classroomId", classroomId)
            .getResultList();
}
@Override
public void deleteAnnouncement(AnnouncementEntity entity) {
    getSession().delete(entity);
}
}
