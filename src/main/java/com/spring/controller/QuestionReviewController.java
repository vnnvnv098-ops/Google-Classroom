
package com.spring.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.dto.QuestionResponseDTO;
import com.spring.dto.UserDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.entity.QuestionResponseEntity.ResponseStatus;
import com.spring.service.ClassMemberService;
import com.spring.service.QuestionResponseService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class QuestionReviewController {

    private final ClassMemberService classMemberService;
    private final QuestionResponseService questionResponseService;

    // Question Review List
    @GetMapping("/teacher/question-review/{classroomId}")
    public String showQuestionReview(
            @PathVariable("classroomId") String classroomId,
            @RequestParam(value = "tab", defaultValue = "to-review") String tab,
            HttpSession session,
            Model model) {

        // Check Login
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // Check Classroom Membership
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // Check Teacher Permission
        String role = member.getMemberRole();

        if (!"OWNER".equals(role)
                && !"CO_TEACHER".equals(role)
                && !"TEACHER".equals(role)) {

            return "redirect:/dashboard";
        }

        // Set Classroom Information
        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("member", member);

        // Set Active Tab
        if (!"reviewed".equals(tab)) {
            tab = "to-review";
        }

        model.addAttribute("activeTab", tab);

        // Get To Review Responses
        if ("to-review".equals(tab)) {

            List<QuestionResponseDTO> responses =
                    questionResponseService.getResponsesByClassroomIdAndStatus(
                            classroomId,
                            ResponseStatus.SUBMITTED);

            model.addAttribute("responses", responses);
        }

        // Get Reviewed Responses
        else if ("reviewed".equals(tab)) {

            List<QuestionResponseDTO> responses =
                    questionResponseService.getResponsesByClassroomIdAndStatus(
                            classroomId,
                            ResponseStatus.RETURNED);

            model.addAttribute("responses", responses);
        }

        return "teacher/question-review";
    }

    // Question Response Detail
    @GetMapping("/teacher/question-response/{classroomId}/{responseId}")
    public String showQuestionResponseDetail(
            @PathVariable("classroomId") String classroomId,
            @PathVariable("responseId") String responseId,
            HttpSession session,
            Model model) {

        // Check Login
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // Check Classroom Membership
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // Check Teacher Permission
        String role = member.getMemberRole();

        if (!"OWNER".equals(role)
                && !"CO_TEACHER".equals(role)
                && !"TEACHER".equals(role)) {

            return "redirect:/dashboard";
        }

        // Get Response
        QuestionResponseDTO response =
                questionResponseService.getByResponseId(responseId);

        if (response == null
                || !classroomId.equals(response.getClassroomId())) {

            return "redirect:/teacher/question-review/" + classroomId;
        }

        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("member", member);
        model.addAttribute("response", response);

        return "teacher/question-response-detail";
    }

    // Return Short Answer Response
    @PostMapping("/teacher/question-response/{classroomId}/{responseId}/return")
    public String returnQuestionResponse(
            @PathVariable("classroomId") String classroomId,
            @PathVariable("responseId") String responseId,
            @RequestParam("marks") BigDecimal marks,
            @RequestParam(value = "feedback", required = false) String feedback,
            HttpSession session) {

        // Check Login
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // Check Classroom Membership
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // Check Teacher Permission
        String role = member.getMemberRole();

        if (!"OWNER".equals(role)
                && !"CO_TEACHER".equals(role)
                && !"TEACHER".equals(role)) {

            return "redirect:/dashboard";
        }

        // Get Response
        QuestionResponseDTO response =
                questionResponseService.getByResponseId(responseId);

        if (response == null
                || !classroomId.equals(response.getClassroomId())
                || !"SUBMITTED".equals(response.getStatus())
                || !"SHORT_ANSWER".equals(response.getQuestionType())) {

            return "redirect:/teacher/question-review/"
                    + classroomId + "?tab=to-review";
        }

        // Validate Marks
        if (marks == null
                || marks.compareTo(BigDecimal.ZERO) < 0
                || response.getQuestionPoints() == null
                || marks.compareTo(response.getQuestionPoints()) > 0) {

            return "redirect:/teacher/question-response/"
                    + classroomId + "/" + responseId
                    + "?error=invalidMarks";
        }

        // Update Response
        response.setMarks(marks);
        response.setFeedback(feedback);
        response.setStatus("RETURNED");
        response.setReturnedAt(LocalDateTime.now());

        boolean updated =
                questionResponseService.updateResponse(response);

        if (!updated) {
            return "redirect:/teacher/question-review/"
                    + classroomId + "?tab=to-review";
        }

        // Redirect to Reviewed Tab
        return "redirect:/teacher/question-review/"
                + classroomId + "?tab=reviewed";
    }
}
