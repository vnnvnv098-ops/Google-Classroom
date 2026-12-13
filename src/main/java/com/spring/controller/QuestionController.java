package com.spring.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.dto.QuestionDTO;
import com.spring.dto.QuestionOptionDTO;
import com.spring.dto.QuestionResponseDTO;
import com.spring.dto.UserDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.entity.QuestionOptionEntity;
import com.spring.service.ClassMemberService;
import com.spring.service.QuestionOptionService;
import com.spring.service.QuestionResponseService;
import com.spring.service.QuestionService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/question")
public class QuestionController {

    private final QuestionService questionService;
    private final QuestionOptionService optionService;
    private final QuestionResponseService responseService;
    private final ClassMemberService classMemberService;

    // Check whether user can manage questions
    private boolean canManageQuestion(String classroomId, String userId) {

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, userId);

        if (member == null) {
            return false;
        }

        return "OWNER".equals(member.getMemberRole())
                || "CO_TEACHER".equals(member.getMemberRole())
                || "TEACHER".equals(member.getMemberRole());
    }

    // Create Question
    @PostMapping("/create")
    public String createQuestion(
            @RequestParam("classroomId") String classroomId,
            @RequestParam("title") String title,
            @RequestParam(value = "instructions", required = false)
            String instructions,
            @RequestParam("questionType") String questionType,
            @RequestParam(value = "points", required = false)
            BigDecimal points,
            @RequestParam(value = "visibility", required = false)
            String visibility,
            @RequestParam(value = "dueDate", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dueDate,
            @RequestParam(value = "topicId", required = false)
            String topicId,
            @RequestParam(value = "optionTexts", required = false)
            List<String> optionTexts,
            @RequestParam(value = "correctOptionIndex", required = false)
            Integer correctOptionIndex,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageQuestion(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Validate title and instructions
        if (title == null || title.trim().isEmpty()
                || instructions == null || instructions.trim().isEmpty()) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 4. Prepare Question DTO
        QuestionDTO dto = new QuestionDTO();

        dto.setTitle(title.trim());
        dto.setInstructions(instructions.trim());
        dto.setQuestionType(questionType);
        dto.setPoints(points);
        dto.setVisibility(visibility);
        dto.setDueDate(dueDate);
        dto.setTopicId(topicId);
        dto.setClassroomId(classroomId);
        dto.setUserId(loginUser.getUserId());

        try {

            // 5. Prepare Multiple Choice Options
            List<QuestionOptionEntity> options = new ArrayList<>();

            if ("MULTIPLE_CHOICE".equals(questionType)) {

                if (optionTexts == null || optionTexts.size() < 2
                        || correctOptionIndex == null
                        || correctOptionIndex < 0
                        || correctOptionIndex >= optionTexts.size()) {

                    return "redirect:/classroom/" + classroomId + "/classwork";
                }

                for (int i = 0; i < optionTexts.size(); i++) {

                    String optionText = optionTexts.get(i);

                    if (optionText == null || optionText.trim().isEmpty()) {
                        return "redirect:/classroom/" + classroomId + "/classwork";
                    }

                    QuestionOptionEntity option =
                            new QuestionOptionEntity();

                    option.setOptionText(optionText.trim());
                    option.setCorrect(i == correctOptionIndex);
                    option.setDisplayOrder(i + 1);

                    options.add(option);
                }
            }

            // 6. Save Question
            if ("MULTIPLE_CHOICE".equals(questionType)) {

                questionService.createQuestionWithOptions(dto, options);

            } else {

                questionService.createQuestion(dto);
                
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/classroom/" + classroomId + "/classwork";
    }

    // Update Question
    @PostMapping("/update")
    public String updateQuestion(
            @RequestParam("questionId") String questionId,
            @RequestParam("classroomId") String classroomId,
            @RequestParam("title") String title,
            @RequestParam(value = "instructions", required = false)
            String instructions,
            @RequestParam(value = "questionType", required = false)
            String questionType,
            @RequestParam(value = "points", required = false)
            BigDecimal points,
            @RequestParam(value = "visibility", required = false)
            String visibility,
            @RequestParam(value = "dueDate", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dueDate,
            @RequestParam(value = "topicId", required = false)
            String topicId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageQuestion(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Check existing question
        QuestionDTO existingQuestion =
                questionService.getByQuestionId(questionId);

        if (existingQuestion == null
                || !classroomId.equals(existingQuestion.getClassroomId())) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 4. Check question owner
        if (!loginUser.getUserId().equals(existingQuestion.getUserId())) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 5. Validate input
        if (title == null || title.trim().isEmpty()
                || instructions == null || instructions.trim().isEmpty()) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 6. Prepare Question DTO
        QuestionDTO dto = new QuestionDTO();

        dto.setQuestionId(questionId);
        dto.setTitle(title.trim());
        dto.setInstructions(instructions.trim());
        dto.setQuestionType(questionType);
        dto.setPoints(points);
        dto.setVisibility(visibility);
        dto.setDueDate(dueDate);
        dto.setTopicId(topicId);

        try {
            questionService.updateQuestion(dto);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/classroom/" + classroomId + "/classwork";
    }

    // Delete Question
    @PostMapping("/delete")
    public String deleteQuestion(
            @RequestParam("questionId") String questionId,
            @RequestParam("classroomId") String classroomId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageQuestion(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Check question
        QuestionDTO question =
                questionService.getByQuestionId(questionId);

        if (question == null
                || !classroomId.equals(question.getClassroomId())) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 4. Check question owner
        if (!loginUser.getUserId().equals(question.getUserId())) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 5. Soft Delete Question
        questionService.deleteQuestion(questionId);

        return "redirect:/classroom/" + classroomId + "/classwork";
    }

    // Student Question List
    @GetMapping("/student/list/{classroomId}")
    public String viewStudentQuestionList(
            @PathVariable("classroomId") String classroomId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check Student membership
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, loginUser.getUserId());

        if (member == null
                || !"STUDENT".equals(member.getMemberRole())) {
            return "redirect:/dashboard";
        }

        // 3. Get student questions
        List<QuestionDTO> questions =
                questionService.getStudentQuestionsByClassroomId(classroomId);

        // 4. Add data to model
        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("questionList", questions);
        model.addAttribute("currentDateTime", LocalDateTime.now());

        return "student/question-list";
    }

    // Student Question Detail
    @GetMapping("/student/detail/{questionId}")
    public String viewStudentQuestionDetail(
            @PathVariable("questionId") String questionId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Get question
        QuestionDTO question =
                questionService.getByQuestionId(questionId);

        if (question == null
                || !"PUBLIC_TO_CLASS".equals(question.getVisibility())) {
            return "redirect:/dashboard";
        }

        // 3. Check Student membership
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        question.getClassroomId(), loginUser.getUserId());

        if (member == null
                || !"STUDENT".equals(member.getMemberRole())) {
            return "redirect:/dashboard";
        }

        // 4. Get question options
        List<QuestionOptionDTO> options =
                optionService.getOptionsByQuestionId(questionId);

        // Do not expose correct answers to students
        for (QuestionOptionDTO option : options) {
            option.setCorrect(false);
        }

        // 5. Get student's existing response
        QuestionResponseDTO response =
                responseService.getByQuestionIdAndUserId(
                        questionId, loginUser.getUserId());

        // 6. Add data to model
        model.addAttribute("question", question);
        model.addAttribute("optionList", options);
        model.addAttribute("response", response);
        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        return "student/question-detail";
    }

    // Submit Student Response

 // Submit Student Response
 @PostMapping("/student/response/submit")
 public String submitQuestionResponse(
         @RequestParam("questionId") String questionId,
         @RequestParam(value = "answerText", required = false)
         String answerText,
         @RequestParam(value = "optionId", required = false)
         String optionId,
         HttpSession session) {

     // 1. Check login user
     UserDTO loginUser =
             (UserDTO) session.getAttribute("loginUser");

     if (loginUser == null) {
         return "redirect:/login";
     }

     // 2. Get question
     QuestionDTO question =
             questionService.getByQuestionId(questionId);

     if (question == null
             || !"PUBLIC_TO_CLASS".equals(question.getVisibility())) {
         return "redirect:/dashboard";
     }

     // 3. Check Student membership
     ClassMemberEntity member =
             classMemberService.getActiveMemberByClassroomIdAndUserId(
                     question.getClassroomId(), loginUser.getUserId());

     if (member == null
             || !"STUDENT".equals(member.getMemberRole())) {
         return "redirect:/dashboard";
     }

     // 4. Prepare Response DTO
     QuestionResponseDTO dto = new QuestionResponseDTO();

     dto.setQuestionId(questionId);
     dto.setUserId(loginUser.getUserId());
     dto.setAnswerText(answerText);
     dto.setOptionId(optionId);

     try {

         // 5. Submit response with automatic grading
         responseService.submitStudentResponse(dto);

     } catch (Exception e) {
         e.printStackTrace();
     }

     return "redirect:/question/student/detail/" + questionId;
 }

}