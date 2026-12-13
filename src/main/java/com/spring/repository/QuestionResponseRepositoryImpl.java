
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.QuestionResponseEntity;
import com.spring.entity.QuestionResponseEntity.ResponseStatus;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class QuestionResponseRepositoryImpl implements QuestionResponseRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveResponse(QuestionResponseEntity entity) {

        getSession().save(entity);

        return entity.getResponseId();
    }

    @Override
    public QuestionResponseEntity getByResponseId(String responseId) {

        return getSession()
                .createQuery(
                        "select r from QuestionResponseEntity r "
                      + "join fetch r.question "
                      + "join fetch r.user "
                      + "left join fetch r.questionOption "
                      + "where r.responseId = :responseId",
                        QuestionResponseEntity.class)
                .setParameter("responseId", responseId)
                .uniqueResult();
    }

    @Override
    public List<QuestionResponseEntity> getResponsesByQuestionId(
            String questionId) {

        return getSession()
                .createQuery(
                        "select r from QuestionResponseEntity r "
                      + "join fetch r.user "
                      + "left join fetch r.questionOption "
                      + "where r.question.questionId = :questionId "
                      + "order by r.submittedAt DESC",
                        QuestionResponseEntity.class)
                .setParameter("questionId", questionId)
                .getResultList();
    }

    @Override
    public List<QuestionResponseEntity> getResponsesByUserId(String userId) {

        return getSession()
                .createQuery(
                        "select r from QuestionResponseEntity r "
                      + "join fetch r.question "
                      + "left join fetch r.questionOption "
                      + "where r.user.userId = :userId "
                      + "order by r.createdAt DESC",
                        QuestionResponseEntity.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public QuestionResponseEntity getByQuestionIdAndUserId(
            String questionId, String userId) {

        return getSession()
                .createQuery(
                        "select r from QuestionResponseEntity r "
                      + "join fetch r.question "
                      + "join fetch r.user "
                      + "left join fetch r.questionOption "
                      + "where r.question.questionId = :questionId "
                      + "and r.user.userId = :userId",
                        QuestionResponseEntity.class)
                .setParameter("questionId", questionId)
                .setParameter("userId", userId)
                .uniqueResult();
    }

    // Teacher Question Review
    @Override
    public List<QuestionResponseEntity> getResponsesByClassroomIdAndStatus(
            String classroomId, ResponseStatus status) {

        return getSession()
                .createQuery(
                        "select r from QuestionResponseEntity r "
                      + "join fetch r.question q "
                      + "join fetch r.user "
                      + "left join fetch r.questionOption "
                      + "where q.classroom.classroomId = :classroomId "
                      + "and r.status = :status "
                      + "order by r.submittedAt DESC",
                        QuestionResponseEntity.class)
                .setParameter("classroomId", classroomId)
                .setParameter("status", status)
                .getResultList();
    }

    @Override
    public void updateResponse(QuestionResponseEntity entity) {

        getSession().update(entity);
    }

    @Override
    public void deleteResponse(QuestionResponseEntity entity) {

        getSession().delete(entity);
    }
}
