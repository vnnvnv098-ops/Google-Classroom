
package com.spring.controller;

import java.math.BigDecimal;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.dto.AssignmentDTO;
import com.spring.dto.AssignmentSubmissionDTO;
import com.spring.dto.GradeDTO;
import com.spring.dto.UserDTO;
import com.spring.service.AssignmentService;
import com.spring.service.AssignmentSubmissionService;
import com.spring.service.GradeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/grade")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;
    private final AssignmentSubmissionService submissionService;
    private final AssignmentService assignmentService;

    // ==========================================
    // CREATE GRADE
    // ==========================================
    @PostMapping("/create")
    public String createGrade(
            @RequestParam("submissionId") String submissionId,
            @RequestParam("points") BigDecimal points,
            @RequestParam(value = "feedback", required = false)
            String feedback,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
        	
        	if (points == null
        	        || points.compareTo(BigDecimal.ZERO) < 0
        	        || points.compareTo(new BigDecimal("100")) > 0) {

        	    throw new RuntimeException(
        	            "Points must be between 0 and 100.");
        	}
            // Check teacher permission and get submission
            AssignmentSubmissionDTO submission =
                    submissionService.getSubmissionById(
                            submissionId,
                            loginUser.getUserId()
                    );

            if (submission == null) {
                redirectAttributes.addFlashAttribute(
                        "error", "Submission not found.");
                return "redirect:/dashboard";
            }

            GradeDTO dto = new GradeDTO();
            dto.setSubmissionId(submissionId);
            dto.setPoints(points);
            dto.setFeedback(feedback);

            gradeService.createGrade(
                    dto,
                    loginUser.getUserId()
            );

            redirectAttributes.addFlashAttribute(
                    "success", "Grade created successfully.");

            return 
            		redirectToStudentWork(
                    submissionId,
                    loginUser.getUserId()
            );

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());

            return redirectToStudentWork(
                    submissionId,
                    loginUser.getUserId()
            );
        }
    }

    // ==========================================
    // UPDATE GRADE
    // ==========================================
    @PostMapping("/update")
    public String updateGrade(
            @RequestParam("gradeId") String gradeId,
            @RequestParam("submissionId") String submissionId,
            @RequestParam("points") BigDecimal points,
            @RequestParam(value = "feedback", required = false)
            String feedback,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
        	
        	  // Validate points (0 - 100)
            if (points == null
                    || points.compareTo(BigDecimal.ZERO) < 0
                    || points.compareTo(new BigDecimal("100")) > 0) {

                throw new RuntimeException(
                        "Points must be between 0 and 100.");
            }
            // Check teacher permission
            AssignmentSubmissionDTO submission =
                    submissionService.getSubmissionById(
                            submissionId,
                            loginUser.getUserId()
                    );

            if (submission == null) {
                redirectAttributes.addFlashAttribute(
                        "error", "Submission not found.");
                return "redirect:/dashboard";
            }

            GradeDTO dto = new GradeDTO();
            dto.setGradeId(gradeId);
            dto.setSubmissionId(submissionId);
            dto.setPoints(points);
            dto.setFeedback(feedback);

            gradeService.updateGrade(
                    dto,
                    loginUser.getUserId()
            );

            redirectAttributes.addFlashAttribute(
                    "success", "Grade updated successfully.");

            return redirectToStudentWork(
                    submissionId,
                    loginUser.getUserId()
            );

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());

            return redirectToStudentWork(
                    submissionId,
                    loginUser.getUserId()
            );
        }
    }

    // ==========================================
    // DELETE GRADE
    // ==========================================
    @PostMapping("/delete")
    public String deleteGrade(
            @RequestParam("gradeId") String gradeId,
            @RequestParam("submissionId") String submissionId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            // Check teacher permission
            submissionService.getSubmissionById(
                    submissionId,
                    loginUser.getUserId()
            );

            gradeService.deleteGrade(
                    gradeId,
                    loginUser.getUserId()
            );

            redirectAttributes.addFlashAttribute(
                    "success", "Grade deleted successfully.");

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return redirectToStudentWork(
                submissionId,
                loginUser.getUserId()
        );}

    // ==========================================
    // RETURN GRADE TO STUDENT
    // ==========================================
    @PostMapping("/return")
    public String returnGrade(
            @RequestParam("gradeId") String gradeId,
            @RequestParam("submissionId") String submissionId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            // Check teacher permission
            submissionService.getSubmissionById(
                    submissionId,
                    loginUser.getUserId()
            );

            gradeService.returnGrade(
                    gradeId,
                    loginUser.getUserId()
            );

            redirectAttributes.addFlashAttribute(
                    "success", "Grade returned successfully.");

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return redirectToStudentWork(
                submissionId,
                loginUser.getUserId()
        );}

    // ==========================================
    // REDIRECT TO STUDENT WORK TAB
    // ==========================================
   
    private String redirectToStudentWork(
            String submissionId,
            String teacherId) {

        try {
            AssignmentSubmissionDTO submission =
                    submissionService.getSubmissionById(
                            submissionId,
                            teacherId
                    );

            AssignmentDTO assignment =
                    assignmentService.getByAssignmentId(
                            submission.getAssignmentId()
                    );

            if (assignment == null) {
                return "redirect:/dashboard";
            }

            return "redirect:/classroom/"
                    + assignment.getClassroomId()
                    + "/assignment/"
                    + submission.getAssignmentId()
                    + "?tab=student-work&submissionId="
                    + submissionId;

        } catch (RuntimeException e) {
            return "redirect:/dashboard";
        }
    }
}
