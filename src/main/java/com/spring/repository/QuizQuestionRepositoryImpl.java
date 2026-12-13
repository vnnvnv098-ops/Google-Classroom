
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.QuizQuestionEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class QuizQuestionRepositoryImpl implements QuizQuestionRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    // Save Quiz Question
    @Override
    public String saveQuizQuestion(QuizQuestionEntity entity) {

        getSession().save(entity);

        return entity.getQuizQuestionId();
    }

    // Get Question By ID
    @Override
    public QuizQuestionEntity getByQuizQuestionId(
            String quizQuestionId) {

        return getSession()
                .createQuery(
                        "select distinct q from QuizQuestionEntity q "
                      + "join fetch q.quiz "
                      + "left join fetch q.options "
                      + "where q.quizQuestionId = :quizQuestionId",
                        QuizQuestionEntity.class)
                .setParameter("quizQuestionId", quizQuestionId)
                .uniqueResult();
    }

    // Get All Questions By Quiz ID
    @Override
    public List<QuizQuestionEntity> getQuestionsByQuizId(
            String quizId) {

        return getSession()
                .createQuery(
                        "select distinct q from QuizQuestionEntity q "
                      + "join fetch q.quiz "
                      + "left join fetch q.options "
                      + "where q.quiz.quizId = :quizId "
                      + "order by q.displayOrder ASC",
                        QuizQuestionEntity.class)
                .setParameter("quizId", quizId)
                .getResultList();
    }

    // Update Quiz Question
    @Override
    public void updateQuizQuestion(QuizQuestionEntity entity) {

        getSession().update(entity);
    }

    // Delete Quiz Question
    @Override
    public void deleteQuizQuestion(QuizQuestionEntity entity) {

        getSession().delete(entity);
    }
}
