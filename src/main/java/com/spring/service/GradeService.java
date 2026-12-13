
package com.spring.service;

import java.util.List;

import com.spring.dto.GradeDTO;

public interface GradeService {

    public String createGrade(GradeDTO dto, String teacherId);

    public GradeDTO getGradeById(String gradeId);

    public GradeDTO getGradeBySubmissionId(String submissionId);

    public List<GradeDTO> getAllGrades();

    public String updateGrade(GradeDTO dto, String teacherId);

    public String deleteGrade(String gradeId, String teacherId);

    public void returnGrade(String gradeId, String teacherId);
}
