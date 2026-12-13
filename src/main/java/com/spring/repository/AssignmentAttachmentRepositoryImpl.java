
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;

import com.spring.entity.AssignmentAttachmentEntity;

@Repository
@RequiredArgsConstructor
public class AssignmentAttachmentRepositoryImpl implements AssignmentAttachmentRepository {

    private final SessionFactory factory;

    @Override
    public Integer saveAttachment(AssignmentAttachmentEntity attachment) {

        Session session = factory.getCurrentSession();

        session.save(attachment);

        return 1;
    }

    @Override
    public AssignmentAttachmentEntity getAttachmentById(String attachmentId) {

        Session session = factory.getCurrentSession();

        return session.get(AssignmentAttachmentEntity.class, attachmentId);
    }

    @Override
    public List<AssignmentAttachmentEntity> getAttachmentsByAssignmentId(String assignmentId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "FROM AssignmentAttachmentEntity WHERE assignment.assignmentId = :assignmentId",
                AssignmentAttachmentEntity.class)
                .setParameter("assignmentId", assignmentId)
                .getResultList();
    }

    @Override
    public Integer updateAttachment(AssignmentAttachmentEntity attachment) {

        Session session = factory.getCurrentSession();

        session.merge(attachment);

        return 1;
    }

    @Override
    public Integer deleteAttachment(String attachmentId) {

        Session session = factory.getCurrentSession();

        AssignmentAttachmentEntity attachment =
                session.get(AssignmentAttachmentEntity.class, attachmentId);

        if (attachment == null) {
            return 0;
        }

        session.delete(attachment);

        return 1;
    }

}
