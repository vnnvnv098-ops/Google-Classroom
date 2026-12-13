
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.GradeEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class GradeRepositoryImpl implements GradeRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveGrade(GradeEntity entity) {

        return (String) getSession().save(entity);
    }

    @Override
    public GradeEntity getByGradeId(String gradeId) {

        GradeEntity obj = getSession().get(GradeEntity.class, gradeId);

        if (obj == null) {
            throw new RuntimeException("No Grade Found");
        }

        return obj;
    }

    @Override
    public GradeEntity getBySubmissionId(String submissionId) {

        GradeEntity obj = getSession().createQuery(
                "from GradeEntity g "
              + "where g.submission.submissionId = :submissionId",
                GradeEntity.class)
                .setParameter("submissionId", submissionId)
                .uniqueResult();

        return obj;
    }

    @Override
    public List<GradeEntity> getAllGrades() {

        return getSession()
                .createQuery("from GradeEntity", GradeEntity.class)
                .getResultList();
    }

    @Override
    public String updateGrade(GradeEntity entity) {

        GradeEntity grade = (GradeEntity) getSession().merge(entity);

        return grade.getGradeId();
    }

    @Override
    public String deleteGrade(String gradeId) {

        GradeEntity grade = getSession().get(GradeEntity.class, gradeId);

        if (grade == null) {
            throw new RuntimeException("No Grade Found");
        }

        getSession().delete(grade);

        return grade.getGradeId();
    }
}
