
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.SubmissionAttachmentEntity;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class SubmissionAttachmentRepositoryImpl
        implements SubmissionAttachmentRepository {

    private final SessionFactory factory;

    @Override
    public Integer saveAttachment(SubmissionAttachmentEntity attachment) {

        Session session = factory.getCurrentSession();

        session.save(attachment);

        return 1;
    }

    @Override
    public List<SubmissionAttachmentEntity> findBySubmissionId(String submissionId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "FROM SubmissionAttachmentEntity a " +
                "WHERE a.submission.submissionId = :submissionId",
                SubmissionAttachmentEntity.class)
            .setParameter("submissionId", submissionId)
            .getResultList();
    }

    @Override
    public SubmissionAttachmentEntity findByAttachmentId(String attachmentId) {

        Session session = factory.getCurrentSession();

        return session.get(SubmissionAttachmentEntity.class, attachmentId);
    }

    @Override
    public Integer deleteAttachment(String attachmentId) {

        Session session = factory.getCurrentSession();

        SubmissionAttachmentEntity attachment =
                session.get(SubmissionAttachmentEntity.class, attachmentId);

        if (attachment == null) {
            return 0;
        }

        session.delete(attachment);

        return 1;
    }
}
