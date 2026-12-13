
package com.spring.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.spring.dto.AssignmentDTO;
import com.spring.dto.AssignmentSubmissionDTO;
import com.spring.dto.ClassMemberDTO;
import com.spring.dto.GradeCellDTO;
import com.spring.dto.GradeDTO;
import com.spring.dto.GradeOverviewDTO;
import com.spring.dto.UserDTO;

import com.spring.entity.ClassMemberEntity;

import com.spring.service.AssignmentService;
import com.spring.service.AssignmentSubmissionService;
import com.spring.service.ClassMemberService;
import com.spring.service.GradeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ClassroomGradeController {

    private final ClassMemberService classMemberService;
    private final AssignmentService assignmentService;
    private final AssignmentSubmissionService submissionService;
    private final GradeService gradeService;

    // ==========================================
    // DISPLAY STUDENT LIST
    // ==========================================


@GetMapping("/classroom/{classroomId}/grades")
public String showGradeStudents(
        @PathVariable("classroomId") String classroomId,
        HttpSession session,
        Model model) {

    UserDTO loginUser =
            (UserDTO) session.getAttribute("loginUser");

    if (loginUser == null) {
        return "redirect:/login";
    }

    // Check classroom membership
    ClassMemberEntity member =
            classMemberService.getActiveMemberByClassroomIdAndUserId(
                    classroomId,
                    loginUser.getUserId()
            );

    if (member == null) {
        return "redirect:/dashboard";
    }

    // Check teacher permission
    String role = member.getMemberRole();

    if (!"OWNER".equals(role)
            && !"CO_TEACHER".equals(role)
            && !"TEACHER".equals(role)) {

        return "redirect:/classroom/"
                + classroomId + "/classwork";
    }

    // 1. Get classroom students
    List<ClassMemberDTO> students =
            classMemberService.getStudentsByClassroomId(
                    classroomId
            );

    // 2. Get classroom assignments
    List<AssignmentDTO> assignments =
            assignmentService.getAssignmentsByClassroomId(
                    classroomId
            );

    // 3. Prepare submission and grade maps
    Map<String, Map<String, AssignmentSubmissionDTO>> submissionMap =
            new HashMap<>();

    Map<String, GradeDTO> gradeMap =
            new HashMap<>();

    // 4. Get submissions for each assignment
    for (AssignmentDTO assignment : assignments) {

        List<AssignmentSubmissionDTO> submissions =
                submissionService.getSubmissionsByAssignment(
                        assignment.getAssignmentId(),
                        loginUser.getUserId()
                );

        for (AssignmentSubmissionDTO submission : submissions) {

            String studentId = submission.getUserId();

            // Store submission by studentId and assignmentId
            submissionMap
                    .computeIfAbsent(studentId, k -> new HashMap<>())
                    .put(assignment.getAssignmentId(), submission);

            // 5. Get grade for this submission
            GradeDTO grade =
                    gradeService.getGradeBySubmissionId(
                            submission.getSubmissionId()
                    );

            if (grade != null) {
                gradeMap.put(
                        submission.getSubmissionId(),
                        grade
                );
            }
        }
    }

    // 6. Send data to JSP
    model.addAttribute("member", member);
    model.addAttribute("classroom", member.getClassroom());
    model.addAttribute("students", students);
    model.addAttribute("assignments", assignments);
    model.addAttribute("submissionMap", submissionMap);
    model.addAttribute("gradeMap", gradeMap);

    return "teacher/grades";
}

    // ==========================================
    // DISPLAY SELECTED STUDENT GRADES
    // ==========================================

    @GetMapping("/classroom/{classroomId}/grades/student/{userId}")
    public String showStudentGrades(
            @PathVariable("classroomId") String classroomId,
            @PathVariable("userId") String userId,
            HttpSession session,
            Model model) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // Check classroom membership
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        loginUser.getUserId()
                );

        if (member == null) {
            return "redirect:/dashboard";
        }

        // Check teacher permission
        String role = member.getMemberRole();

        if (!"OWNER".equals(role)
                && !"CO_TEACHER".equals(role)
                && !"TEACHER".equals(role)) {

            return "redirect:/classroom/"
                    + classroomId + "/classwork";
        }

        // Check selected student belongs to this classroom
        List<ClassMemberDTO> students =
                classMemberService.getStudentsByClassroomId(
                        classroomId
                );

        ClassMemberDTO selectedStudent = null;

        for (ClassMemberDTO student : students) {

            if (userId.equals(student.getUserId())) {
                selectedStudent = student;
                break;
            }
        }

        if (selectedStudent == null) {
            return "redirect:/classroom/"
                    + classroomId + "/grades";
        }

        // Get classroom assignments
        List<AssignmentDTO> assignments =
                assignmentService.getAssignmentsByClassroomId(
                        classroomId
                );

        // Build selected student's grade overview
        GradeOverviewDTO overview = new GradeOverviewDTO();

        overview.setUserId(selectedStudent.getUserId());
        overview.setUserName(selectedStudent.getUserName());

        List<GradeCellDTO> gradeCells = new ArrayList<>();

        for (AssignmentDTO assignment : assignments) {

            GradeCellDTO cell = new GradeCellDTO();

            cell.setAssignmentId(assignment.getAssignmentId());
            cell.setAssignmentTitle(assignment.getTitle());
            cell.setAssignmentPoints(assignment.getPoints());

            // Find this student's submission
            List<AssignmentSubmissionDTO> submissions =
                    submissionService.getSubmissionsByAssignment(
                            assignment.getAssignmentId(),
                            loginUser.getUserId()
                    );

            AssignmentSubmissionDTO selectedSubmission = null;

            for (AssignmentSubmissionDTO submission : submissions) {

                if (userId.equals(submission.getUserId())) {
                    selectedSubmission = submission;
                    break;
                }
            }

            // No submission
            if (selectedSubmission == null) {

                cell.setSubmissionStatus("NOT_SUBMITTED");

            } else {

                cell.setSubmissionId(
                        selectedSubmission.getSubmissionId()
                );

                cell.setSubmissionStatus(
                        selectedSubmission.getStatus()
                );

                // Find grade for this submission
                GradeDTO grade =
                        gradeService.getGradeBySubmissionId(
                                selectedSubmission.getSubmissionId()
                        );

                if (grade != null) {

                    cell.setGradeId(grade.getGradeId());
                    cell.setPoints(grade.getPoints());
                    cell.setReturned(grade.isReturned());

                } else if ("TURNED_IN".equals(
                        selectedSubmission.getStatus())) {

                    cell.setSubmissionStatus("NEEDS_GRADING");
                }
            }

            gradeCells.add(cell);
        }

        overview.setGrades(gradeCells);

        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("student", selectedStudent);
        model.addAttribute("gradeOverview", overview);

        return "teacher/student-grades";
    }
}
