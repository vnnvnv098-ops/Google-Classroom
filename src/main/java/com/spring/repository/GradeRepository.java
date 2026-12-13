
package com.spring.repository;

import java.util.List;

import com.spring.entity.GradeEntity;

public interface GradeRepository {

    public String saveGrade(GradeEntity entity);

    public GradeEntity getByGradeId(String gradeId);

    public GradeEntity getBySubmissionId(String submissionId);

    public List<GradeEntity> getAllGrades();

    public String updateGrade(GradeEntity entity);

    public String deleteGrade(String gradeId);
}
