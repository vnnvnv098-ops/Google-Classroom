
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.AssignmentSubmissionEntity;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class AssignmentSubmissionRepositoryImpl
        implements AssignmentSubmissionRepository {

    private final SessionFactory factory;

    @Override
    public Integer saveSubmission(AssignmentSubmissionEntity submission) {

        Session session = factory.getCurrentSession();

        session.save(submission);

        return 1;
    }

    @Override
    public AssignmentSubmissionEntity findBySubmissionId(String submissionId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "SELECT DISTINCT s FROM AssignmentSubmissionEntity s " +
                "LEFT JOIN FETCH s.assignment a " +
                "LEFT JOIN FETCH a.user " +
                "LEFT JOIN FETCH s.user " +
                "LEFT JOIN FETCH s.attachments " +
                "WHERE s.submissionId = :submissionId",
                AssignmentSubmissionEntity.class)
            .setParameter("submissionId", submissionId)
            .uniqueResult();
    }

    @Override
    public AssignmentSubmissionEntity findByAssignmentAndUser(
            String assignmentId, String userId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "SELECT DISTINCT s FROM AssignmentSubmissionEntity s " +
                "LEFT JOIN FETCH s.assignment " +
                "LEFT JOIN FETCH s.user " +
                "LEFT JOIN FETCH s.attachments " +
                "WHERE s.assignment.assignmentId = :assignmentId " +
                "AND s.user.userId = :userId",
                AssignmentSubmissionEntity.class)
            .setParameter("assignmentId", assignmentId)
            .setParameter("userId", userId)
            .uniqueResult();
    }


@Override
public List<AssignmentSubmissionEntity> findByAssignmentId(
        String assignmentId) {

    Session session = factory.getCurrentSession();

    return session.createQuery(
            "SELECT DISTINCT s FROM AssignmentSubmissionEntity s " +
            "LEFT JOIN FETCH s.user " +
            "LEFT JOIN FETCH s.assignment " +
            "LEFT JOIN FETCH s.attachments " +
            "WHERE s.assignment.assignmentId = :assignmentId",
            AssignmentSubmissionEntity.class)
        .setParameter("assignmentId", assignmentId)
        .getResultList();
}


    @Override
    public List<AssignmentSubmissionEntity> findByUserId(String userId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "SELECT DISTINCT s FROM AssignmentSubmissionEntity s " +
                "LEFT JOIN FETCH s.assignment " +
                "WHERE s.user.userId = :userId",
                AssignmentSubmissionEntity.class)
            .setParameter("userId", userId)
            .getResultList();
    }

    @Override
    public Integer updateSubmission(AssignmentSubmissionEntity submission) {

        Session session = factory.getCurrentSession();

        session.update(submission);

        return 1;
    }

    @Override
    public Integer deleteSubmission(String submissionId) {

        Session session = factory.getCurrentSession();

        AssignmentSubmissionEntity submission =
                session.get(AssignmentSubmissionEntity.class, submissionId);

        if (submission == null) {
            return 0;
        }

        session.delete(submission);

        return 1;
    }
    @Override
    public List<AssignmentSubmissionEntity> findTurnedInByClassroomId(
            String classroomId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "SELECT DISTINCT s FROM AssignmentSubmissionEntity s " +
                "JOIN FETCH s.user " +
                "JOIN FETCH s.assignment a " +
                "LEFT JOIN FETCH s.attachments " +
                "WHERE a.classroom.classroomId = :classroomId " +
                "AND s.status = :status " +
                "ORDER BY s.submittedAt DESC",
                AssignmentSubmissionEntity.class)
            .setParameter("classroomId", classroomId)
            .setParameter(
                "status",
                AssignmentSubmissionEntity.SubmissionStatus.TURNED_IN)
            .getResultList();
    }
    @Override
    public List<AssignmentSubmissionEntity> findReturnedByClassroomId(
            String classroomId) {

        Session session = factory.getCurrentSession();

        return session.createQuery(
                "SELECT DISTINCT s FROM AssignmentSubmissionEntity s " +
                "JOIN FETCH s.user " +
                "JOIN FETCH s.assignment a " +
                "LEFT JOIN FETCH s.attachments " +
                "WHERE a.classroom.classroomId = :classroomId " +
                "AND s.status = :status " +
                "ORDER BY s.returnedAt DESC",
                AssignmentSubmissionEntity.class)
            .setParameter("classroomId", classroomId)
            .setParameter(
                "status",
                AssignmentSubmissionEntity.SubmissionStatus.RETURNED)
            .getResultList();
    }
}
