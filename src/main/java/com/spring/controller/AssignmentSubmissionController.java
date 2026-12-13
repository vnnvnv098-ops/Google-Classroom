package com.spring.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.dto.AssignmentDTO;
import com.spring.dto.AssignmentSubmissionDTO;
import com.spring.dto.UserDTO;
import com.spring.service.AssignmentService;
import com.spring.service.AssignmentSubmissionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/submission")
@RequiredArgsConstructor
public class AssignmentSubmissionController {

    private final AssignmentSubmissionService submissionService;
    private final AssignmentService assignmentService;

    // ==========================================
    // STUDENT: View own submission
    // ==========================================
    @GetMapping("/assignment/{assignmentId}")
    public String getSubmission(
            @PathVariable String assignmentId,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            AssignmentDTO assignment = assignmentService.getByAssignmentId(assignmentId);

            if (assignment == null) {
                redirectAttributes.addFlashAttribute("error", "Assignment not found.");
                return "redirect:/dashboard";
            }

            AssignmentSubmissionDTO submission =
                    submissionService.getSubmission(assignmentId, loginUser.getUserId());

            model.addAttribute("assignmentObj", assignment);
            model.addAttribute("submissionObj", submission);

            return "student/submission";
            
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/dashboard";
        }
    }

    // ==========================================
    // STUDENT: Save draft
    // ==========================================
    @PostMapping("/save-draft")
    public String saveDraft(
            @ModelAttribute("submissionObj") AssignmentSubmissionDTO dto,

            @RequestParam(value = "files", required = false)
            MultipartFile[] files,

            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            submissionService.saveDraft(
                    dto,
                    loginUser.getUserId(),
                    files
            );

            redirectAttributes.addFlashAttribute(
                    "success",
                    "Draft saved successfully."
            );

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        return "redirect:/submission/assignment/" + dto.getAssignmentId();
    }

    // ==========================================
    // STUDENT: Turn in assignment
    // ==========================================
    @PostMapping("/turn-in/{submissionId}")
    public String turnInAssignment(
            @PathVariable String submissionId,
            @RequestParam String assignmentId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            submissionService.turnInAssignment(submissionId, loginUser.getUserId());

            redirectAttributes.addFlashAttribute("success", "Assignment turned in successfully.");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/submission/assignment/" + assignmentId;
    }

    // ==========================================
    // STUDENT: Unsubmit assignment
    // ==========================================
    @PostMapping("/unsubmit/{submissionId}")
    public String unsubmitAssignment(
            @PathVariable String submissionId,
            @RequestParam String assignmentId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            submissionService.unsubmitAssignment(submissionId, loginUser.getUserId());

            redirectAttributes.addFlashAttribute("success", "Assignment unsubmitted successfully.");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/submission/assignment/" + assignmentId;
    }

    // ==========================================
    // STUDENT: Upload submission attachments
    // ==========================================
    @PostMapping("/upload/{submissionId}")
    public String uploadAttachments(
            @PathVariable String submissionId,
            @RequestParam String assignmentId,
            @RequestParam(value = "files", required = false) MultipartFile[] files,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            submissionService.uploadAttachments(
                    submissionId,
                    loginUser.getUserId(),
                    files
            );

            redirectAttributes.addFlashAttribute("success", "Files uploaded successfully.");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/submission/assignment/" + assignmentId;
    }

    // ==========================================
    // STUDENT: Delete submission attachment
    // ==========================================
    @PostMapping("/attachment/delete")
    public String deleteAttachment(
            @RequestParam String attachmentId,
            @RequestParam String assignmentId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            submissionService.deleteAttachment(
                    attachmentId,
                    loginUser.getUserId()
            );

            redirectAttributes.addFlashAttribute("success", "Attachment deleted successfully.");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/submission/assignment/" + assignmentId;
    }

    // ==========================================
    // TEACHER: View submissions for an assignment
    // ==========================================
   

    // ==========================================
    // TEACHER: View one student's submission
    // ==========================================
   

 // ==========================================
 // TEACHER: Return submission with marks
 // ==========================================
 @PostMapping("/teacher/return/{submissionId}")
 public String returnSubmission(
         @PathVariable String submissionId,
         @ModelAttribute AssignmentSubmissionDTO dto,
         HttpSession session,
         RedirectAttributes redirectAttributes) {

     UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

     if (loginUser == null) {
         return "redirect:/login";
     }

     try {
         AssignmentSubmissionDTO submission =
                 submissionService.getSubmissionById(
                         submissionId,
                         loginUser.getUserId()
                 );

         if (submission == null) {
             redirectAttributes.addFlashAttribute(
                     "error", "Submission not found."
             );
             return "redirect:/dashboard";
         }

         AssignmentDTO assignment =
                 assignmentService.getByAssignmentId(
                         submission.getAssignmentId()
                 );

         if (assignment == null) {
             redirectAttributes.addFlashAttribute(
                     "error", "Assignment not found."
             );
             return "redirect:/dashboard";
         }

         submissionService.returnSubmission(
                 submissionId,
                 loginUser.getUserId(),
                 dto
         );

         redirectAttributes.addFlashAttribute(
                 "success", "Submission returned successfully."
         );

         // Return ပြီးရင် Student Work tab ကို ပြန်သွားမယ်
         return "redirect:/classroom/"
                 + assignment.getClassroomId()
                 + "/assignment/"
                 + submission.getAssignmentId()
                 + "?tab=student-work&submissionId="
                 + submissionId;

     } catch (IllegalArgumentException e) {

         redirectAttributes.addFlashAttribute(
                 "error", e.getMessage()
         );

         // Error ဖြစ်ရင်လည်း မူလ Student Work နေရာကို ပြန်သွားမယ်
         if (dto.getAssignmentId() != null) {

             AssignmentDTO assignment =
                     assignmentService.getByAssignmentId(
                             dto.getAssignmentId()
                     );

             if (assignment != null) {
                 return "redirect:/classroom/"
                         + assignment.getClassroomId()
                         + "/assignment/"
                         + dto.getAssignmentId()
                         + "?tab=student-work&submissionId="
                         + submissionId;
             }
         }

         return "redirect:/dashboard";
     }
 }

}