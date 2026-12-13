
package com.spring.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.dto.CommentDTO;
import com.spring.dto.UserDTO;
import com.spring.service.CommentService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/comment")
public class CommentController {

    private final CommentService commentService;

    // Create Comment
    @PostMapping("/create")
    public String createComment(
            @RequestParam("announcementId") String announcementId,
            @RequestParam("classroomId") String classroomId,
            @RequestParam("content") String content,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            CommentDTO dto = new CommentDTO();

            dto.setAnnouncementId(announcementId);
            dto.setContent(content);
            dto.setUserId(loginUser.getUserId());

            commentService.createComment(dto);

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Comment added successfully.");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", e.getMessage());
        }

        return "redirect:/classroom/" + classroomId;
    }

    // Update Comment
    @PostMapping("/update")
    public String updateComment(
            @RequestParam("commentId") String commentId,
            @RequestParam("classroomId") String classroomId,
            @RequestParam("content") String content,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        CommentDTO dto = new CommentDTO();

        dto.setCommentId(commentId);
        dto.setContent(content);
        dto.setUserId(loginUser.getUserId());

        boolean updated = commentService.updateComment(dto);

        if (updated) {
            redirectAttributes.addFlashAttribute(
                    "successMessage", "Comment updated successfully.");
        } else {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", "Unable to update this comment.");
        }

        return "redirect:/classroom/" + classroomId;
    }

    // Delete Comment
    @PostMapping("/delete")
    public String deleteComment(
            @RequestParam("commentId") String commentId,
            @RequestParam("classroomId") String classroomId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        boolean deleted = commentService.deleteComment(
                commentId,
                loginUser.getUserId());

        if (deleted) {
            redirectAttributes.addFlashAttribute(
                    "successMessage", "Comment deleted successfully.");
        } else {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", "Unable to delete this comment.");
        }

        return "redirect:/classroom/" + classroomId;
    }
}
