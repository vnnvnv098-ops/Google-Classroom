package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.QuestionEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class QuestionRepositoryImpl implements QuestionRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveQuestion(QuestionEntity entity) {

        getSession().save(entity);

        return entity.getQuestionId();
    }

    @Override
    public QuestionEntity getByQuestionId(String questionId) {

        return getSession()
                .createQuery(
                        "select q from QuestionEntity q "
                      + "join fetch q.classroom "
                      + "join fetch q.user "
                      + "where q.questionId = :questionId "
                      + "and q.isDeleted = false",
                        QuestionEntity.class)
                .setParameter("questionId", questionId)
                .uniqueResult();
    }

    @Override
    public List<QuestionEntity> getQuestionsByClassroomId(String classroomId) {

        return getSession()
                .createQuery(
                        "select q from QuestionEntity q "
                      + "join fetch q.classroom "
                      + "join fetch q.user "
                      + "where q.classroom.classroomId = :classroomId "
                      + "and q.isDeleted = false "
                      + "order by q.createdAt DESC",
                        QuestionEntity.class)
                .setParameter("classroomId", classroomId)
                .getResultList();
    }

    @Override
    public List<QuestionEntity> getStudentQuestionsByClassroomId(
            String classroomId) {

        return getSession()
                .createQuery(
                        "select q from QuestionEntity q "
                      + "join fetch q.classroom "
                      + "join fetch q.user "
                      + "where q.classroom.classroomId = :classroomId "
                      + "and q.visibility = :visibility "
                      + "and q.isArchived = false "
                      + "and q.isDeleted = false "
                      + "order by q.createdAt DESC",
                        QuestionEntity.class)
                .setParameter("classroomId", classroomId)
                .setParameter(
                        "visibility",
                        QuestionEntity.Visibility.PUBLIC_TO_CLASS)
                .getResultList();
    }

    @Override
    public void updateQuestion(QuestionEntity entity) {

        getSession().update(entity);
    }

    @Override
    public void deleteQuestion(QuestionEntity entity) {

        entity.setDeleted(true);

        getSession().update(entity);
    }
}