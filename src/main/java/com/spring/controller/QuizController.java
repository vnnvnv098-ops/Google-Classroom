
package com.spring.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpSession;
import com.spring.dto.QuizQuestionDTO;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.dto.QuizAnswerDTO;
import com.spring.dto.QuizAttemptDTO;
import com.spring.dto.QuizDTO;
import com.spring.dto.QuizOptionDTO;
import com.spring.dto.QuizQuestionFormDTO;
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
@RequestMapping("/quiz")
public class QuizController {

    private final QuizService quizService;
    private final ClassMemberService classMemberService;
    private final QuizQuestionService quizQuestionService;
    private final QuizOptionService quizOptionService;
    private final QuizAttemptService quizAttemptService;
    private final QuizAnswerService quizAnswerService;

    // Check whether user can manage quizzes
    private boolean canManageQuiz(
            String classroomId,
            String userId) {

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

    // Teacher Quiz List
    @GetMapping("/teacher/list/{classroomId}")
    public String viewTeacherQuizList(
            @org.springframework.web.bind.annotation.PathVariable(
                    "classroomId") String classroomId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageQuiz(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Get quizzes
        List<QuizDTO> quizzes =
                quizService.getQuizzesByClassroomId(classroomId);

        // 4. Get classroom member
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        loginUser.getUserId());

        // 5. Add data to model
        model.addAttribute("quizList", quizzes);
        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        return "teacher/quiz-list";
    }
    
 // Show Create Quiz Page
    @GetMapping("/create/{classroomId}")
    public String showCreateQuizPage(
            @org.springframework.web.bind.annotation.PathVariable(
                    "classroomId") String classroomId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageQuiz(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Get classroom member
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        loginUser.getUserId());

        // 4. Add data to model
        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        // 5. Open Create Quiz Page
        return "teacher/create-quiz";
    }
    
 // 
 // Show Add / Edit Quiz Questions Page
    @GetMapping("/questions/{quizId}")
    public String showAddQuizQuestionsPage(
            @org.springframework.web.bind.annotation.PathVariable(
                    "quizId") String quizId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Get Quiz
        QuizDTO quiz = quizService.getByQuizId(quizId);

        if (quiz == null) {
            return "redirect:/dashboard";
        }

        String classroomId = quiz.getClassroomId();

        // 3. Check classroom permission
        if (!canManageQuiz(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 4. Get classroom member
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        loginUser.getUserId());

        // 5. Get existing questions
        List<QuizQuestionDTO> questions =
                quizQuestionService.getQuestionsByQuizId(quizId);

        // 6. Get options for each question
        Map<String, List<QuizOptionDTO>> optionsMap =
                new LinkedHashMap<>();

        for (QuizQuestionDTO question : questions) {

            List<QuizOptionDTO> options =
                    quizOptionService.getOptionsByQuestionId(
                            question.getQuizQuestionId());

            optionsMap.put(
                    question.getQuizQuestionId(),
                    options);
        }

        // 7. Add data to Model
        model.addAttribute("quiz", quiz);
        model.addAttribute("questions", questions);
        model.addAttribute("optionsMap", optionsMap);
        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("member", member);

        // 8. Check whether this quiz already has questions
        model.addAttribute("isEditMode", !questions.isEmpty());

        return "teacher/add-quiz-questions";
    }



@PostMapping("/create")
public String createQuiz(
        @RequestParam("classroomId") String classroomId,
        @RequestParam("title") String title,
        @RequestParam(value = "instructions", required = false)
        String instructions,
        @RequestParam(value = "dueDate", required = false)
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime dueDate,
        @RequestParam(value = "timeLimitMinutes", required = false)
        Integer timeLimitMinutes,
        HttpSession session) {

    UserDTO loginUser =
            (UserDTO) session.getAttribute("loginUser");

    if (loginUser == null) {
        return "redirect:/login";
    }

    if (!canManageQuiz(classroomId, loginUser.getUserId())) {
        return "redirect:/dashboard";
    }

    if (title == null || title.trim().isEmpty()
            || (timeLimitMinutes != null && timeLimitMinutes < 0)) {
        return "redirect:/classroom/"
                + classroomId + "/classwork";
    }

    try {
        QuizDTO dto = new QuizDTO();

        dto.setTitle(title.trim());
        dto.setInstructions(instructions);
        dto.setDueDate(dueDate);
        dto.setTimeLimitMinutes(timeLimitMinutes);
        dto.setClassroomId(classroomId);
        dto.setUserId(loginUser.getUserId());

        // Save Quiz and get generated Quiz ID
        String quizId = quizService.createQuiz(dto);

        // Go to Add Quiz Questions Page
        return "redirect:/quiz/questions/" + quizId;

    } catch (Exception e) {
        e.printStackTrace();

        return "redirect:/classroom/"
                + classroomId + "/classwork";
    }
    
}

    



@PostMapping("/questions/save")
public String saveQuizQuestions(
        @ModelAttribute QuizQuestionFormDTO form,
        HttpSession session) {

    UserDTO loginUser =
            (UserDTO) session.getAttribute("loginUser");

    if (loginUser == null) {
        return "redirect:/login";
    }

    QuizDTO quiz = quizService.getByQuizId(form.getQuizId());

    if (quiz == null) {
        return "redirect:/dashboard";
    }

    String classroomId = quiz.getClassroomId();

    if (!canManageQuiz(classroomId, loginUser.getUserId())) {
        return "redirect:/dashboard";
    }

    List<QuizQuestionFormDTO.QuestionForm> questions =
            form.getQuestions();

    if (questions == null || questions.isEmpty()) {
        return "redirect:/quiz/questions/" + form.getQuizId();
    }

    // Get existing questions
    List<QuizQuestionDTO> existingQuestions =
            quizQuestionService.getQuestionsByQuizId(form.getQuizId());

    Map<String, QuizQuestionDTO> existingQuestionMap =
            new LinkedHashMap<>();

    for (QuizQuestionDTO existing : existingQuestions) {
        existingQuestionMap.put(
                existing.getQuizQuestionId(),
                existing);
    }

    // Validate submitted questions
    for (QuizQuestionFormDTO.QuestionForm question : questions) {

        if (question.getQuestionText() == null
                || question.getQuestionText().trim().isEmpty()) {
            return "redirect:/quiz/questions/" + form.getQuizId();
        }

        if (question.getPoints() == null
                || question.getPoints().compareTo(BigDecimal.ZERO) <= 0) {
            return "redirect:/quiz/questions/" + form.getQuizId();
        }

        String type = question.getQuestionType();

        if (!"MULTIPLE_CHOICE".equals(type)
                && !"TRUE_FALSE".equals(type)
                && !"SHORT_ANSWER".equals(type)) {
            return "redirect:/quiz/questions/" + form.getQuizId();
        }

        if ("MULTIPLE_CHOICE".equals(type)
                || "TRUE_FALSE".equals(type)) {

            List<QuizQuestionFormDTO.OptionForm> options =
                    question.getOptions();

            if (options == null
                    || options.isEmpty()
                    || question.getCorrectOptionIndex() == null
                    || question.getCorrectOptionIndex() < 0
                    || question.getCorrectOptionIndex() >= options.size()) {

                return "redirect:/quiz/questions/" + form.getQuizId();
            }

            if ("MULTIPLE_CHOICE".equals(type)
                    && options.size() < 2) {
                return "redirect:/quiz/questions/" + form.getQuizId();
            }

            if ("TRUE_FALSE".equals(type)
                    && options.size() != 2) {
                return "redirect:/quiz/questions/" + form.getQuizId();
            }

            for (QuizQuestionFormDTO.OptionForm option : options) {

                if (option.getOptionText() == null
                        || option.getOptionText().trim().isEmpty()) {
                    return "redirect:/quiz/questions/" + form.getQuizId();
                }
            }
        }
    }

    try {

        int questionOrder = 1;

        Set<String> retainedQuestionIds = new HashSet<>();

        for (QuizQuestionFormDTO.QuestionForm question : questions) {

            String questionId = question.getQuizQuestionId();

            boolean isNewQuestion =
                    questionId == null || questionId.trim().isEmpty();

            // Existing question ID must belong to this quiz
            if (!isNewQuestion
                    && !existingQuestionMap.containsKey(questionId)) {
                return "redirect:/quiz/questions/" + form.getQuizId();
            }

            // Prepare Question DTO
            QuizQuestionDTO questionDTO = new QuizQuestionDTO();

            questionDTO.setQuizQuestionId(
                    isNewQuestion ? null : questionId);

            questionDTO.setQuestionText(
                    question.getQuestionText().trim());

            questionDTO.setQuestionType(
                    question.getQuestionType());

            questionDTO.setPoints(question.getPoints());

            questionDTO.setDisplayOrder(questionOrder++);

            questionDTO.setQuizId(form.getQuizId());

            // Create or Update Question
            if (isNewQuestion) {

                questionId =
                        quizQuestionService.createQuizQuestion(questionDTO);

                if (questionId == null || questionId.trim().isEmpty()) {
                    throw new IllegalStateException(
                            "Failed to create question.");
                }

            } else {

                boolean updated =
                        quizQuestionService.updateQuizQuestion(questionDTO);

                if (!updated) {
                    throw new IllegalStateException(
                            "Failed to update question.");
                }
            }

            retainedQuestionIds.add(questionId);

            // Get existing options for this question
            List<QuizOptionDTO> existingOptions =
                    quizOptionService.getOptionsByQuestionId(questionId);

            Map<String, QuizOptionDTO> existingOptionMap =
                    new LinkedHashMap<>();

            for (QuizOptionDTO existingOption : existingOptions) {
                existingOptionMap.put(
                        existingOption.getQuizOptionId(),
                        existingOption);
            }

            Set<String> retainedOptionIds = new HashSet<>();

            // Save options for Multiple Choice / True False
            if (!"SHORT_ANSWER".equals(question.getQuestionType())) {

                List<QuizQuestionFormDTO.OptionForm> options =
                        question.getOptions();

                int optionOrder = 1;

                for (int i = 0; i < options.size(); i++) {

                    QuizQuestionFormDTO.OptionForm option =
                            options.get(i);

                    String optionId = option.getQuizOptionId();

                    boolean isNewOption =
                            optionId == null || optionId.trim().isEmpty();

                    // Existing option ID must belong to this question
                    if (!isNewOption
                            && !existingOptionMap.containsKey(optionId)) {
                        return "redirect:/quiz/questions/" + form.getQuizId();
                    }

                    QuizOptionDTO optionDTO = new QuizOptionDTO();

                    optionDTO.setQuizOptionId(
                            isNewOption ? null : optionId);

                    optionDTO.setOptionText(
                            option.getOptionText().trim());

                    optionDTO.setCorrect(
                            i == question.getCorrectOptionIndex());

                    optionDTO.setDisplayOrder(optionOrder++);

                    optionDTO.setQuizQuestionId(questionId);

                    // Create or Update Option
                    if (isNewOption) {

                        optionId =
                                quizOptionService.createQuizOption(optionDTO);

                        if (optionId == null || optionId.trim().isEmpty()) {
                            throw new IllegalStateException(
                                    "Failed to create option.");
                        }

                    } else {

                        boolean updated =
                                quizOptionService.updateQuizOption(optionDTO);

                        if (!updated) {
                            throw new IllegalStateException(
                                    "Failed to update option.");
                        }
                    }

                    retainedOptionIds.add(optionId);
                }
            }

            // Delete options removed from the form
            for (QuizOptionDTO existingOption : existingOptions) {

                if (!retainedOptionIds.contains(
                        existingOption.getQuizOptionId())) {

                    quizOptionService.deleteQuizOption(
                            existingOption.getQuizOptionId());
                }
            }
        }

        // Delete questions removed from the form
        for (QuizQuestionDTO existingQuestion : existingQuestions) {

            String existingQuestionId =
                    existingQuestion.getQuizQuestionId();

            if (!retainedQuestionIds.contains(existingQuestionId)) {

                // Delete its options first
                List<QuizOptionDTO> options =
                        quizOptionService.getOptionsByQuestionId(
                                existingQuestionId);

                for (QuizOptionDTO option : options) {
                    quizOptionService.deleteQuizOption(
                            option.getQuizOptionId());
                }

                // Then delete the question
                quizQuestionService.deleteQuizQuestion(
                        existingQuestionId);
            }
        }

        // Recalculate Quiz Total Points
        List<QuizQuestionDTO> savedQuestions =
                quizQuestionService.getQuestionsByQuizId(
                        form.getQuizId());

        BigDecimal totalPoints = BigDecimal.ZERO;

        for (QuizQuestionDTO savedQuestion : savedQuestions) {

            if (savedQuestion.getPoints() != null) {
                totalPoints = totalPoints.add(
                        savedQuestion.getPoints());
            }
        }

        // Update total points in quizzes table
        boolean totalPointsUpdated =
                quizService.updateTotalPoints(
                        form.getQuizId(),
                        totalPoints);

        if (!totalPointsUpdated) {
            throw new IllegalStateException(
                    "Failed to update quiz total points.");
        }

        return "redirect:/classroom/"
                + classroomId + "/classwork";

    } catch (Exception e) {

        e.printStackTrace();

        return "redirect:/quiz/questions/" + form.getQuizId();
    }
}

    // Update Quiz
    @PostMapping("/update")
    public String updateQuiz(
            @RequestParam("quizId") String quizId,
            @RequestParam("classroomId") String classroomId,
            @RequestParam("title") String title,
            @RequestParam(value = "instructions", required = false)
            String instructions,
            @RequestParam(value = "dueDate", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dueDate,
            @RequestParam(value = "timeLimitMinutes", required = false)
            Integer timeLimitMinutes,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageQuiz(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Validate input
        if (quizId == null
                || title == null
                || title.trim().isEmpty()
                || (timeLimitMinutes != null
                    && timeLimitMinutes < 0)) {

            return "redirect:/classroom/"
                    + classroomId + "/classwork";
        }

        // 4. Check quiz
        QuizDTO existingQuiz =
                quizService.getByQuizId(quizId);

        if (existingQuiz == null
                || !classroomId.equals(
                        existingQuiz.getClassroomId())) {

            return "redirect:/classroom/"
                    + classroomId + "/classwork";
        }

        // 5. Prepare Quiz DTO
        QuizDTO dto = new QuizDTO();

        dto.setQuizId(quizId);
        dto.setTitle(title.trim());
        dto.setInstructions(instructions);
        dto.setDueDate(dueDate);
        dto.setTimeLimitMinutes(timeLimitMinutes);

        // 6. Update Quiz
        quizService.updateQuiz(dto);

        return "redirect:/classroom/"
                + classroomId + "/classwork";
    }

    // Delete Quiz
    @PostMapping("/delete")
    public String deleteQuiz(
            @RequestParam("quizId") String quizId,
            @RequestParam("classroomId") String classroomId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageQuiz(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Check quiz
        QuizDTO existingQuiz =
                quizService.getByQuizId(quizId);

        if (existingQuiz == null
                || !classroomId.equals(
                        existingQuiz.getClassroomId())) {

            return "redirect:/classroom/"
                    + classroomId + "/classwork";
        }

        // 4. Soft Delete Quiz
        quizService.deleteQuiz(quizId);

        return "redirect:/classroom/"
                + classroomId + "/classwork";
    }

 // Teacher Quiz Detail / Preview
 @GetMapping("/detail/{quizId}")
 public String viewQuizDetail(
         @org.springframework.web.bind.annotation.PathVariable("quizId")
         String quizId,
         HttpSession session,
         Model model) {

     // 1. Check login user
     UserDTO loginUser =
             (UserDTO) session.getAttribute("loginUser");

     if (loginUser == null) {
         return "redirect:/login";
     }

     // 2. Get Quiz
     QuizDTO quiz = quizService.getByQuizId(quizId);

     if (quiz == null) {
         return "redirect:/dashboard";
     }

     String classroomId = quiz.getClassroomId();

     // 3. Check classroom permission
     if (!canManageQuiz(classroomId, loginUser.getUserId())) {
         return "redirect:/dashboard";
     }

     // 4. Get classroom member
     ClassMemberEntity member =
             classMemberService.getActiveMemberByClassroomIdAndUserId(
                     classroomId,
                     loginUser.getUserId());

     // 5. Get Questions
     List<QuizQuestionDTO> questions =
             quizQuestionService.getQuestionsByQuizId(quizId);

     // 6. Get Options for each Question
     Map<String, List<QuizOptionDTO>> optionsMap =
             new LinkedHashMap<>();

     for (QuizQuestionDTO question : questions) {
         List<QuizOptionDTO> options =
                 quizOptionService.getOptionsByQuestionId(
                         question.getQuizQuestionId());

         optionsMap.put(
                 question.getQuizQuestionId(),
                 options);
     }

     // 7. Add data to Model
     model.addAttribute("quiz", quiz);
     model.addAttribute("questions", questions);
     model.addAttribute("optionsMap", optionsMap);
     model.addAttribute("classroom", member.getClassroom());
     model.addAttribute("member", member);

     return "teacher/quiz-detail";
 }
 
//Teacher View Student Quiz Submissions
@GetMapping("/teacher/submissions/{quizId}")
public String viewQuizSubmissions(
      @org.springframework.web.bind.annotation.PathVariable("quizId")
      String quizId,
      HttpSession session,
      Model model) {

  // 1. Check login user
  UserDTO loginUser =
          (UserDTO) session.getAttribute("loginUser");

  if (loginUser == null) {
      return "redirect:/login";
  }

  // 2. Get Quiz
  QuizDTO quiz = quizService.getByQuizId(quizId);

  if (quiz == null) {
      return "redirect:/dashboard";
  }

  String classroomId = quiz.getClassroomId();

  // 3. Check classroom permission
  if (!canManageQuiz(classroomId, loginUser.getUserId())) {
      return "redirect:/dashboard";
  }

  // 4. Get classroom member
  ClassMemberEntity member =
          classMemberService.getActiveMemberByClassroomIdAndUserId(
                  classroomId,
                  loginUser.getUserId());

  // 5. Get Student Attempts
  List<QuizAttemptDTO> attemptList =
          quizAttemptService.getQuizAttemptsByQuizId(quizId);

  // 6. Add data to Model
  model.addAttribute("quiz", quiz);
  model.addAttribute("attemptList", attemptList);
  model.addAttribute("classroom", member.getClassroom());
  model.addAttribute("member", member);

  return "teacher/quiz-submissions";
}
@GetMapping("/teacher/review/{attemptId}")
public String reviewQuizAttempt(
        @PathVariable("attemptId") String attemptId,
        HttpSession session,
        Model model) {

    UserDTO loginUser =
            (UserDTO) session.getAttribute("loginUser");

    if (loginUser == null) {
        return "redirect:/login";
    }

    // Get student attempt
    QuizAttemptDTO attempt =
            quizAttemptService.getQuizAttemptById(attemptId);

    if (attempt == null) {
        return "redirect:/dashboard";
    }

    // Get quiz
    QuizDTO quiz =
            quizService.getByQuizId(attempt.getQuizId());

    if (quiz == null) {
        return "redirect:/dashboard";
    }

    String classroomId = quiz.getClassroomId();

    // Check teacher permission
    if (!canManageQuiz(classroomId, loginUser.getUserId())) {
        return "redirect:/dashboard";
    }

    ClassMemberEntity member =
            classMemberService.getActiveMemberByClassroomIdAndUserId(
                    classroomId,
                    loginUser.getUserId());

    if (member == null) {
        return "redirect:/dashboard";
    }

    // Get student's answers
    List<QuizAnswerDTO> answerList =
            quizAnswerService.getAnswersByAttemptId(attemptId);

    model.addAttribute("quiz", quiz);
    model.addAttribute("attempt", attempt);
    model.addAttribute("answerList", answerList);
    model.addAttribute("classroom", member.getClassroom());
    model.addAttribute("member", member);

    return "teacher/quiz-review";
}


//Teacher Grade Student Short Answer
@PostMapping("/teacher/grade-answer")
public String gradeQuizAnswer(
     @RequestParam("quizAnswerId") String quizAnswerId,
     @RequestParam("attemptId") String attemptId,
     @RequestParam("marks") BigDecimal marks,
     @RequestParam("isCorrect") Boolean isCorrect,
     @RequestParam(value = "feedback", required = false)
     String feedback,
     HttpSession session) {

 // 1. Check login user
 UserDTO loginUser =
         (UserDTO) session.getAttribute("loginUser");

 if (loginUser == null) {
     return "redirect:/login";
 }

 // 2. Get student answer
 QuizAnswerDTO answer =
         quizAnswerService.getByQuizAnswerId(quizAnswerId);

 if (answer == null
         || !attemptId.equals(answer.getAttemptId())) {
     return "redirect:/dashboard";
 }

 // 3. Only Short Answer can be graded manually
 if (!"SHORT_ANSWER".equals(answer.getQuestionType())) {
     return "redirect:/quiz/teacher/review/" + attemptId;
 }

 // 4. Get student attempt
 QuizAttemptDTO attempt =
         quizAttemptService.getQuizAttemptById(attemptId);

 if (attempt == null) {
     return "redirect:/dashboard";
 }

 // 5. Get quiz
 QuizDTO quiz =
         quizService.getByQuizId(attempt.getQuizId());

 if (quiz == null) {
     return "redirect:/dashboard";
 }

 // 6. Check teacher permission
 String classroomId = quiz.getClassroomId();

 if (!canManageQuiz(classroomId, loginUser.getUserId())) {
     return "redirect:/dashboard";
 }

 // 7. Check marks
 if (marks == null
         || marks.compareTo(BigDecimal.ZERO) < 0
         || marks.compareTo(answer.getQuestionPoints()) > 0
         || isCorrect == null) {

     return "redirect:/quiz/teacher/review/" + attemptId;
 }

 // 8. Grade answer
 boolean graded = quizAnswerService.gradeShortAnswer(
         quizAnswerId,
         marks,
         isCorrect,
         feedback
 );

 // 9. Back to Student Review Page
 return "redirect:/quiz/teacher/review/" + attemptId;
}


}
