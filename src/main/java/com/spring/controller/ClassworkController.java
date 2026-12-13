
package com.spring.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.dto.MaterialDTO;
import com.spring.dto.QuestionDTO;
import com.spring.dto.QuizDTO;
import com.spring.dto.AssignmentSubmissionDTO;
import com.spring.dto.UserDTO;
import com.spring.dto.AssignmentDTO;
import com.spring.dto.AssignmentAttachmentDTO;
import com.spring.dto.TopicDTO;
import com.spring.dto.GradeDTO;

import com.spring.entity.ClassMemberEntity;

import com.spring.service.MaterialService;
import com.spring.service.QuestionService;
import com.spring.service.QuizService;
import com.spring.service.AssignmentSubmissionService;
import com.spring.service.AssignmentService;
import com.spring.service.AssignmentAttachmentService;
import com.spring.service.ClassMemberService;
import com.spring.service.TopicService;
import com.spring.service.GradeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class ClassworkController {

    private final ClassMemberService classMemberService;
    private final TopicService topicService;
    private final AssignmentService assignmentService;
    private final AssignmentAttachmentService attachmentService;
    private final AssignmentSubmissionService submissionService;
    private final MaterialService materialService;
    private final QuestionService questionService;
    private final QuizService quizService;

    // Added for Grade feature
    private final GradeService gradeService;


    // Display Classwork Page

@GetMapping("/classroom/{classroomId}/classwork")
public String showClasswork(
        @PathVariable("classroomId") String classroomId,
        HttpSession session,
        Model model) {

    UserDTO loginUser =
            (UserDTO) session.getAttribute("loginUser");

    if (loginUser == null) {
        return "redirect:/login";
    }

    ClassMemberEntity member =
            classMemberService.getActiveMemberByClassroomIdAndUserId(
                    classroomId, loginUser.getUserId());

    if (member == null) {
        return "redirect:/dashboard";
    }

    model.addAttribute("member", member);
    model.addAttribute("classroom", member.getClassroom());

    // Get Topics
    List<TopicDTO> topics =
            topicService.getTopicsByClassroomId(classroomId);

    model.addAttribute("topics", topics);

    // Get Assignments
    List<AssignmentDTO> assignments =
            assignmentService.getAssignmentsByClassroomId(classroomId);

    model.addAttribute("assignments", assignments);

    // Get Materials
    List<MaterialDTO> materials =
            materialService.getByClassroomId(classroomId);

    model.addAttribute("materials", materials);

 // Get Quizzes By Role

    String role = member.getMemberRole();

    List<QuizDTO> quizList;

    if ("OWNER".equals(role)
            || "CO_TEACHER".equals(role)
            || "TEACHER".equals(role)) {

        quizList =
                quizService.getQuizzesByClassroomId(classroomId);

    } else if ("STUDENT".equals(role)) {

        quizList =
                quizService.getStudentQuizzesByClassroomId(classroomId);

    } else {
        return "redirect:/dashboard";
    }

    model.addAttribute("quizList", quizList);
    
   
 // Get Questions By Role
    List<QuestionDTO> questionList;

    if ("OWNER".equals(role)
            || "CO_TEACHER".equals(role)
            || "TEACHER".equals(role)) {

        questionList =
                questionService.getQuestionsByClassroomId(classroomId);

    } else if ("STUDENT".equals(role)) {

        questionList =
                questionService.getStudentQuestionsByClassroomId(classroomId);

    } else {
        return "redirect:/dashboard";
    }

    model.addAttribute("questionList", questionList);

    // Teacher Classwork Page
    if ("OWNER".equals(role)
            || "CO_TEACHER".equals(role)
            || "TEACHER".equals(role)) {

        Map<String, List<AssignmentAttachmentDTO>>
                assignmentAttachmentMap = new HashMap<>();

        for (AssignmentDTO assignment : assignments) {

            List<AssignmentAttachmentDTO> attachments =
                    attachmentService.getAttachmentsByAssignmentId(
                            assignment.getAssignmentId());

            assignmentAttachmentMap.put(
                    assignment.getAssignmentId(), attachments);
        }

        model.addAttribute(
                "assignmentAttachmentMap", assignmentAttachmentMap);

        return "teacher/classwork";
    }

    // Student Classwork Page
    if ("STUDENT".equals(role)) {
        return "student/classwork";
    }

    System.out.println("Unknown Role: " + role);

    return "redirect:/dashboard";
}


    // Display Create Material Page

    @GetMapping("/classroom/{classroomId}/material/create")
    public String showCreateMaterialPage(
            @PathVariable("classroomId") String classroomId,
            HttpSession session,
            Model model) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        String role = member.getMemberRole();

        if (!"OWNER".equals(role)
                && !"CO_TEACHER".equals(role)
                && !"TEACHER".equals(role)) {

            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        List<TopicDTO> topics =
                topicService.getTopicsByClassroomId(classroomId);

        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("topics", topics);

        return "teacher/material-create";
    }


    // Display Assignment Details Page

    @GetMapping("/classroom/{classroomId}/assignment/{assignmentId}")
    public String showAssignmentDetails(
            @PathVariable("classroomId") String classroomId,
            @PathVariable("assignmentId") String assignmentId,
            @RequestParam(value = "submissionId", required = false)
            String submissionId,
            HttpSession session,
            Model model) {

        // 1. Check login user

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom membership

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // 3. Get assignment by ID

        AssignmentDTO assignment =
                assignmentService.getByAssignmentId(assignmentId);

        if (assignment == null) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 4. Check assignment belongs to this classroom

        if (!classroomId.equals(assignment.getClassroomId())) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 5. Check teacher role

        String role = member.getMemberRole();

        if (!"OWNER".equals(role)
                && !"CO_TEACHER".equals(role)
                && !"TEACHER".equals(role)) {

            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 6. Get assignment attachments

        List<AssignmentAttachmentDTO> attachments =
                attachmentService.getAttachmentsByAssignmentId(
                        assignmentId);

        // 7. Get student submissions

        List<AssignmentSubmissionDTO> submissions =
                submissionService.getSubmissionsByAssignment(
                        assignmentId, loginUser.getUserId());

        // 8. Get selected student submission

        AssignmentSubmissionDTO submissionObj = null;

        if (submissionId != null && !submissionId.trim().isEmpty()) {

            submissionObj =
                    submissionService.getSubmissionById(
                            submissionId, loginUser.getUserId());

            // Make sure selected submission belongs to this assignment

            if (submissionObj == null
                    || !assignmentId.equals(submissionObj.getAssignmentId())) {

                return "redirect:/classroom/" + classroomId
                        + "/assignment/" + assignmentId
                        + "?tab=student-work";
            }
        }

        // 9. Get grade for selected submission
        // Added for Grade feature

        GradeDTO gradeObj = null;

        if (submissionObj != null) {
            gradeObj = gradeService.getGradeBySubmissionId(
                    submissionObj.getSubmissionId());
        }

        // 10. Send data to JSP

        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("assignment", assignment);
        model.addAttribute("attachments", attachments);
        model.addAttribute("submissions", submissions);
        model.addAttribute("submissionObj", submissionObj);

        // Added for Grade feature
        model.addAttribute("gradeObj", gradeObj);

        return "teacher/assignment-details";
    }

}
