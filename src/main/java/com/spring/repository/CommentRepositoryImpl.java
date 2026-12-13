
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.CommentEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class CommentRepositoryImpl implements CommentRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveComment(CommentEntity entity) {

        getSession().save(entity);

        return entity.getCommentId();
    }

    @Override
    public CommentEntity getByCommentId(String commentId) {

        return getSession()
                .createQuery(
                        "select c from CommentEntity c "
                      + "join fetch c.announcement "
                      + "join fetch c.user "
                      + "where c.commentId = :commentId",
                        CommentEntity.class)
                .setParameter("commentId", commentId)
                .uniqueResult();
    }

    @Override
    public List<CommentEntity> getCommentsByAnnouncementId(
            String announcementId) {

        return getSession()
                .createQuery(
                        "select c from CommentEntity c "
                      + "join fetch c.user "
                      + "where c.announcement.announcementId = :announcementId "
                      + "order by c.createdAt ASC",
                        CommentEntity.class)
                .setParameter("announcementId", announcementId)
                .getResultList();
    }

    @Override
    public void deleteComment(CommentEntity entity) {

        getSession().delete(entity);
    }
}
