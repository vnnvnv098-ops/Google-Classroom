
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.QuizOptionEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class QuizOptionRepositoryImpl implements QuizOptionRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    // Save Quiz Option
    @Override
    public String saveQuizOption(QuizOptionEntity entity) {

        getSession().save(entity);

        return entity.getQuizOptionId();
    }

    // Get Option By ID
    @Override
    public QuizOptionEntity getByQuizOptionId(String quizOptionId) {

        return getSession()
                .createQuery(
                        "select o from QuizOptionEntity o "
                      + "join fetch o.quizQuestion "
                      + "where o.quizOptionId = :quizOptionId",
                        QuizOptionEntity.class)
                .setParameter("quizOptionId", quizOptionId)
                .uniqueResult();
    }

    // Get All Options By Question ID
    @Override
    public List<QuizOptionEntity> getOptionsByQuestionId(
            String quizQuestionId) {

        return getSession()
                .createQuery(
                        "select o from QuizOptionEntity o "
                      + "where o.quizQuestion.quizQuestionId = :quizQuestionId "
                      + "order by o.displayOrder ASC",
                        QuizOptionEntity.class)
                .setParameter("quizQuestionId", quizQuestionId)
                .getResultList();
    }

    // Update Quiz Option
    @Override
    public void updateQuizOption(QuizOptionEntity entity) {

        getSession().update(entity);
    }

    // Delete Quiz Option
    @Override
    public void deleteQuizOption(QuizOptionEntity entity) {

        getSession().delete(entity);
    }
}
