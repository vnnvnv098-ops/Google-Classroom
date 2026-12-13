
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.spring.dto.QuizAnswerDTO;
import com.spring.dto.QuizAttemptDTO;
import com.spring.dto.QuizDTO;
import com.spring.dto.QuizOptionDTO;
import com.spring.dto.QuizQuestionDTO;
import com.spring.dto.StudentQuizAnswerDTO;
import com.spring.dto.StudentQuizOptionDTO;
import com.spring.dto.UserDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.service.ClassMemberService;
import com.spring.service.QuizAnswerService;
import com.spring.service.QuizAttemptService;
import com.spring.service.QuizOptionService;
import com.spring.service.QuizQuestionService;
import com.spring.service.QuizService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/quiz/student")
public class StudentQuizController {

    private final QuizService quizService;
    private final QuizAttemptService quizAttemptService;
    private final QuizQuestionService quizQuestionService;
    private final QuizOptionService quizOptionService;
    private final QuizAnswerService quizAnswerService;
    private final ClassMemberService classMemberService;

    // Check Student Membership
    private ClassMemberEntity getStudentMember(
            String classroomId,
            String userId) {

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, userId);

        if (member == null
                || !"STUDENT".equals(member.getMemberRole())) {
            return null;
        }

        return member;
    }

    // Student Quiz Detail
    @GetMapping("/detail/{quizId}")
    public String viewQuizDetail(
            @PathVariable("quizId") String quizId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Get Quiz
        QuizDTO quiz =
                quizService.getByQuizId(quizId);

        if (quiz == null
                || quiz.isArchived()
                || quiz.isDeleted()) {
            return "redirect:/dashboard";
        }

        // 3. Check Student Membership
        ClassMemberEntity member =
                getStudentMember(
                        quiz.getClassroomId(),
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // 4. Check Existing Attempt
        QuizAttemptDTO existingAttempt =
                quizAttemptService.getQuizAttemptByQuizIdAndUserId(
                        quizId,
                        loginUser.getUserId());

        model.addAttribute("quiz", quiz);
        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("existingAttempt", existingAttempt);

        return "student/quiz-detail";
    }

    // Start Quiz
    @PostMapping("/start")
    public String startQuiz(
            @RequestParam("quizId") String quizId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Get Quiz
        QuizDTO quiz =
                quizService.getByQuizId(quizId);

        if (quiz == null
                || quiz.isArchived()
                || quiz.isDeleted()) {
            return "redirect:/dashboard";
        }

        // 3. Check Student Membership
        ClassMemberEntity member =
                getStudentMember(
                        quiz.getClassroomId(),
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        try {

            // 4. Create Attempt
            String attemptId =
                    quizAttemptService.startQuizAttempt(
                            quizId,
                            loginUser.getUserId());

            // 5. Redirect to Quiz Attempt
            return "redirect:/quiz/student/attempt/"
                    + attemptId;

        } catch (Exception e) {

            e.printStackTrace();

            return "redirect:/quiz/student/detail/"
                    + quizId;
        }
    }

    // Student Quiz Attempt Page
    @GetMapping("/attempt/{attemptId}")
    public String viewQuizAttempt(
            @PathVariable("attemptId") String attemptId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Get Attempt
        QuizAttemptDTO attempt =
                quizAttemptService.getQuizAttemptById(attemptId);

        if (attempt == null
                || !loginUser.getUserId().equals(attempt.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Check Attempt Status
        if (!"IN_PROGRESS".equals(attempt.getStatus())) {
            return "redirect:/quiz/student/attempt-status/"
                    + attemptId;
        }

        // 4. Get Quiz
        QuizDTO quiz =
                quizService.getByQuizId(attempt.getQuizId());

        if (quiz == null) {
            return "redirect:/dashboard";
        }

        // 5. Check Student Membership
        ClassMemberEntity member =
                getStudentMember(
                        quiz.getClassroomId(),
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // 6. Get Questions
        List<QuizQuestionDTO> questions =
                quizQuestionService.getQuestionsByQuizId(
                        quiz.getQuizId());


     // 7. Get Options For Each Question
     Map<String, List<StudentQuizOptionDTO>> optionsMap =
             new HashMap<>();

     for (QuizQuestionDTO question : questions) {

         List<StudentQuizOptionDTO> options =
                 quizOptionService.getStudentOptionsByQuestionId(
                         question.getQuizQuestionId());

         optionsMap.put(
                 question.getQuizQuestionId(),
                 options);
     }


     // 8. Get Existing Saved Answers
     List<StudentQuizAnswerDTO> answers =
             quizAnswerService.getStudentAnswersByAttemptId(
                     attemptId);

     Map<String, StudentQuizAnswerDTO> answerMap =
             new HashMap<>();

     for (StudentQuizAnswerDTO answer : answers) {

         answerMap.put(
                 answer.getQuizQuestionId(),
                 answer);
     }

        // 9. Add Data To Model
        model.addAttribute("quiz", quiz);
        model.addAttribute("attempt", attempt);
        model.addAttribute("questions", questions);
        model.addAttribute("optionsMap", optionsMap);
        model.addAttribute("answerMap", answerMap);

        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        return "student/quiz-attempt";
    }

    // Auto-save Student Answer
    @PostMapping("/answer")
    @ResponseBody
    public Map<String, Object> saveAnswer(
            @RequestParam("attemptId") String attemptId,
            @RequestParam("quizQuestionId") String quizQuestionId,
            @RequestParam(value = "quizOptionId", required = false)
            String quizOptionId,
            @RequestParam(value = "answerText", required = false)
            String answerText,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            response.put("success", false);
            response.put("message", "Please login first.");
            return response;
        }

        // 2. Get Attempt
        QuizAttemptDTO attempt =
                quizAttemptService.getQuizAttemptById(attemptId);

        if (attempt == null
                || !loginUser.getUserId().equals(attempt.getUserId())) {

            response.put("success", false);
            response.put("message", "Invalid quiz attempt.");
            return response;
        }

        if (!"IN_PROGRESS".equals(attempt.getStatus())) {
            response.put("success", false);
            response.put("message", "Quiz attempt is not available.");
            return response;
        }

        try {

            // 3. Save Answer
            String answerId =
                    quizAnswerService.saveQuizAnswer(
                            attemptId,
                            quizQuestionId,
                            quizOptionId,
                            answerText);

            response.put("success", true);
            response.put("answerId", answerId);
            response.put("message", "Answer saved successfully.");

        } catch (Exception e) {

            e.printStackTrace();

            response.put("success", false);
            response.put("message", e.getMessage());
        }

        return response;
    }

    // Submit Quiz
    @PostMapping("/submit")
    public String submitQuiz(
            @RequestParam("attemptId") String attemptId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Get Attempt
        QuizAttemptDTO attempt =
                quizAttemptService.getQuizAttemptById(attemptId);

        if (attempt == null
                || !loginUser.getUserId().equals(attempt.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Check Attempt Status
        if (!"IN_PROGRESS".equals(attempt.getStatus())) {
            return "redirect:/quiz/student/attempt-status/"
                    + attemptId;
        }

        try {

            // 4. Submit Attempt
            quizAttemptService.submitQuizAttempt(attemptId);

        } catch (Exception e) {

            e.printStackTrace();

            return "redirect:/quiz/student/attempt/"
                    + attemptId;
        }

        return "redirect:/quiz/student/attempt-status/"
                + attemptId;
    }

    // View Quiz Submission Status / Result
    @GetMapping("/attempt-status/{attemptId}")
    public String viewAttemptStatus(
            @PathVariable("attemptId") String attemptId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Get Attempt
        QuizAttemptDTO attempt =
                quizAttemptService.getQuizAttemptById(attemptId);

        if (attempt == null
                || !loginUser.getUserId().equals(attempt.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Get Quiz
        QuizDTO quiz =
                quizService.getByQuizId(attempt.getQuizId());

        if (quiz == null) {
            return "redirect:/dashboard";
        }

        // 4. Check Student Membership
        ClassMemberEntity member =
                getStudentMember(
                        quiz.getClassroomId(),
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // 5. Show Result Only After Grading
        boolean resultReleased =
                "GRADED".equals(attempt.getStatus());

        model.addAttribute("quiz", quiz);
        model.addAttribute("attempt", attempt);
        model.addAttribute("resultReleased", resultReleased);

        if (resultReleased) {
            model.addAttribute(
                    "totalMarks",
                    attempt.getTotalMarks());
        }

        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        return "student/quiz-submitted";
    }

    // Student Quiz List By Classroom
    @GetMapping("/classroom/{classroomId}")
    public String viewStudentQuizList(
            @PathVariable("classroomId") String classroomId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check Student Membership
        ClassMemberEntity member =
                getStudentMember(
                        classroomId,
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // 3. Get Classroom Quizzes
        List<QuizDTO> quizzes =
                quizService.getAvailableQuizzesByClassroomId(
                        classroomId);

        // 4. Add Data To Model
        model.addAttribute("quizzes", quizzes);
        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        return "student/quiz-list";
    }

}
