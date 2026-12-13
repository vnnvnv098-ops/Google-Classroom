
package com.spring.controller;

import java.io.IOException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.spring.dto.AssignmentAttachmentDTO;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.servlet.http.HttpSession;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.spring.dto.AssignmentDTO;
import com.spring.dto.AssignmentSubmissionDTO;
import com.spring.dto.UserDTO;
import com.spring.entity.AssignmentAttachmentEntity;
import com.spring.entity.ClassMemberEntity;
import com.spring.service.AssignmentAttachmentService;
import com.spring.service.AssignmentService;
import com.spring.service.AssignmentSubmissionService;
import com.spring.service.ClassMemberService;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Controller
@RequestMapping("/assignment")
public class AssignmentController {

	private final AssignmentService assignmentService;
	private final ClassMemberService classMemberService;
	private final AssignmentAttachmentService attachmentService;
	private final AssignmentSubmissionService submissionService;

    // Check whether user can manage assignments
    private boolean canManageAssignment(String classroomId, String userId) {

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

    // Create Assignment

    @GetMapping("/student/detail/{assignmentId}")
    public String viewStudentAssignmentDetail(
            @PathVariable("assignmentId") String assignmentId,
            HttpSession session,
            Model model) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Get assignment
        AssignmentDTO assignment =
                assignmentService.getByAssignmentId(assignmentId);

        if (assignment == null) {
            return "redirect:/dashboard";
        }

        // 3. Check classroom membership
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        assignment.getClassroomId(),
                        loginUser.getUserId());

        if (member == null
                || !"STUDENT".equals(member.getMemberRole())) {
            return "redirect:/dashboard";
        }

        // 4. Get teacher attachments
        List<AssignmentAttachmentDTO> attachments =
                attachmentService.getAttachmentsByAssignmentId(
                        assignmentId);

        // 5. Add data to model
        model.addAttribute("assignmentObj", assignment);
        model.addAttribute("attachmentList", attachments);

        // These two are needed by classroom header
        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        return "student/assignment-detail";
    }
 // Create Assignment With Attachments
 @PostMapping("/create")
 public String createAssignment(
         @RequestParam("classroomId") String classroomId,
         @RequestParam("title") String title,
         @RequestParam(value = "instruction", required = false) String instruction,
         @RequestParam(value = "points", required = false) BigDecimal points,
         @RequestParam(value = "dueDate", required = false)
         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
         LocalDateTime dueDate,
         @RequestParam(value = "topicId", required = false) String topicId,

         // Attachment files
         @RequestParam(value = "attachments", required = false)
         MultipartFile[] attachments,

         // Attachment links
         @RequestParam(value = "linkNames", required = false)
         List<String> linkNames,

         @RequestParam(value = "linkUrls", required = false)
         List<String> linkUrls,

         HttpSession session) {

     // 1. Check login user
     UserDTO loginUser =
             (UserDTO) session.getAttribute("loginUser");

     if (loginUser == null) {
         return "redirect:/login";
     }

     // 2. Check classroom permission
     if (!canManageAssignment(classroomId, loginUser.getUserId())) {
         return "redirect:/dashboard";
     }

     // 3. Validate title
     if (title == null || title.trim().isEmpty()) {
         return "redirect:/classroom/" + classroomId + "/classwork";
     }

     // 4. Prepare Assignment DTO
     AssignmentDTO dto = new AssignmentDTO();

     dto.setTitle(title.trim());
     dto.setInstruction(instruction);
     dto.setPoints(points);
     dto.setDueDate(dueDate);
     dto.setClassroomId(classroomId);
     dto.setUserId(loginUser.getUserId());

     if (topicId != null && !topicId.trim().isEmpty()) {
         dto.setTopicId(topicId);
     }

     // 5. Prepare Attachment List
     List<AssignmentAttachmentEntity> attachmentList =
             new ArrayList<>();

     List<Path> uploadedFiles = new ArrayList<>();

     Path uploadDirectory = Paths.get(
             "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/assignments");

     try {

         Files.createDirectories(uploadDirectory);

         // 6. Upload FILE attachments
         if (attachments != null) {

             long totalSize = 0;

             List<String> allowedExtensions = Arrays.asList(
                     "txt", "pdf", "jpg", "jpeg", "png",
                     "doc", "docx", "ppt", "pptx", "xls", "xlsx");

             for (MultipartFile file : attachments) {

                 if (file == null || file.isEmpty()) {
                     continue;
                 }

                 // Maximum 5MB per file
                 if (file.getSize() > 5 * 1024 * 1024) {
                     throw new IllegalArgumentException(
                             "File size must not exceed 5MB.");
                 }

                 totalSize += file.getSize();

                 // Maximum 10MB total
                 if (totalSize > 10 * 1024 * 1024) {
                     throw new IllegalArgumentException(
                             "Total file size must not exceed 10MB.");
                 }

                 // Get original filename
                 String originalName = file.getOriginalFilename();

                 if (originalName == null || originalName.trim().isEmpty()) {
                     throw new IllegalArgumentException("Invalid filename.");
                 }

                 originalName = Paths.get(originalName)
                         .getFileName().toString();

                 // Get extension
                 int dotIndex = originalName.lastIndexOf(".");

                 if (dotIndex < 0) {
                     throw new IllegalArgumentException(
                             "Invalid file extension.");
                 }

                 String extension = originalName
                         .substring(dotIndex + 1).toLowerCase();

                 if (!allowedExtensions.contains(extension)) {
                     throw new IllegalArgumentException(
                             "File type is not allowed.");
                 }

                 // Generate unique filename
                 String newFileName =
                         UUID.randomUUID().toString() + "." + extension;

                 Path filePath = uploadDirectory.resolve(newFileName);

                 // Save physical file
                 try (java.io.InputStream inputStream = file.getInputStream()) {
                     Files.copy(inputStream, filePath);
                 }

                 uploadedFiles.add(filePath);

                 // Prepare Attachment Entity
                 AssignmentAttachmentEntity attachment =
                         new AssignmentAttachmentEntity();

                 attachment.setAttachmentId(UUID.randomUUID().toString());

                 attachment.setAttachmentType(
                         AssignmentAttachmentEntity.AttachmentType.FILE);

                 attachment.setAttachmentName(originalName);

                 attachment.setAttachmentUrl(
                         "/uploads/assignments/" + newFileName);

                 attachment.setCreatedAt(LocalDateTime.now());

                 attachmentList.add(attachment);
             }
         }

         // 7. Add LINK attachments
         if (linkUrls != null) {

             for (int i = 0; i < linkUrls.size(); i++) {

                 String url = linkUrls.get(i);

                 if (url == null || url.trim().isEmpty()) {
                     continue;
                 }

                 url = url.trim();

                 if (!url.startsWith("https://")
                         && !url.startsWith("http://")) {

                     throw new IllegalArgumentException(
                             "Invalid link URL.");
                 }

                 String linkName = "Link";

                 if (linkNames != null
                         && i < linkNames.size()
                         && linkNames.get(i) != null
                         && !linkNames.get(i).trim().isEmpty()) {

                     linkName = linkNames.get(i).trim();
                 }

                 AssignmentAttachmentEntity attachment =
                         new AssignmentAttachmentEntity();

                 attachment.setAttachmentId(UUID.randomUUID().toString());

                 attachment.setAttachmentType(
                         AssignmentAttachmentEntity.AttachmentType.LINK);

                 attachment.setAttachmentName(linkName);

                 attachment.setAttachmentUrl(url);

                 attachment.setCreatedAt(LocalDateTime.now());

                 attachmentList.add(attachment);
             }
         }

         // 8. Save Assignment and Attachments together
         String assignmentId =
                 assignmentService.createAssignmentWithAttachments(
                         dto,
                         attachmentList);

         if (assignmentId == null || assignmentId.trim().isEmpty()) {
             throw new IllegalArgumentException(
                     "Unable to create assignment.");
         }

     } catch (Exception e) {

         // Remove uploaded physical files if creation fails
         for (Path path : uploadedFiles) {
             try {
                 Files.deleteIfExists(path);
             } catch (IOException ex) {
                 ex.printStackTrace();
             }
         }

         e.printStackTrace();

         return "redirect:/classroom/" + classroomId + "/classwork";
     }

     return "redirect:/classroom/" + classroomId + "/classwork";
 }

//Update Assignment
@PostMapping("/update")
public String updateAssignment(
      @RequestParam("assignmentId") String assignmentId,
      @RequestParam("classroomId") String classroomId,
      @RequestParam("title") String title,
      @RequestParam(value = "instruction", required = false) String instruction,
      @RequestParam(value = "points", required = false) BigDecimal points,
      @RequestParam(value = "dueDate", required = false)
      @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
      LocalDateTime dueDate,
      @RequestParam(value = "topicId", required = false) String topicId,

      // New files
      @RequestParam(value = "attachments", required = false)
      MultipartFile[] attachments,

      // Existing attachments to remove
      @RequestParam(value = "removeAttachmentIds", required = false)
      List<String> removeAttachmentIds,

      // New links
      @RequestParam(value = "linkNames", required = false)
      List<String> linkNames,

      @RequestParam(value = "linkUrls", required = false)
      List<String> linkUrls,

      HttpSession session) {

  // 1. Check login user
  UserDTO loginUser =
          (UserDTO) session.getAttribute("loginUser");

  if (loginUser == null) {
      return "redirect:/login";
  }

  String userId = loginUser.getUserId();

  // 2. Check classroom permission
  if (!canManageAssignment(classroomId, userId)) {
      return "redirect:/dashboard";
  }

  // 3. Validate title
  if (title == null || title.trim().isEmpty()) {
      return "redirect:/classroom/" + classroomId + "/classwork";
  }

  // 4. Check assignment
  AssignmentDTO existingAssignment =
          assignmentService.getByAssignmentId(assignmentId);

  if (existingAssignment == null
          || !classroomId.equals(existingAssignment.getClassroomId())) {
      return "redirect:/classroom/" + classroomId + "/classwork";
  }

  // Attachment service currently allows only assignment owner
  if (!userId.equals(existingAssignment.getUserId())) {
      return "redirect:/classroom/" + classroomId + "/classwork";
  }

  List<Path> uploadedFiles = new ArrayList<>();

  Path uploadDirectory = Paths.get(
          "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/assignments");

  try {

      // 5. Prepare Assignment DTO
      AssignmentDTO dto = new AssignmentDTO();

      dto.setAssignmentId(assignmentId);
      dto.setTitle(title.trim());
      dto.setInstruction(instruction);
      dto.setPoints(points);
      dto.setDueDate(dueDate);

      if (topicId != null && !topicId.trim().isEmpty()) {
          dto.setTopicId(topicId);
      }

      // 6. Prepare new attachment list
      List<AssignmentAttachmentEntity> newAttachments =
              new ArrayList<>();

      Files.createDirectories(uploadDirectory);

      // 7. Upload new FILE attachments
      if (attachments != null) {

          long totalSize = 0;

          List<String> allowedExtensions = Arrays.asList(
                  "txt", "pdf", "jpg", "jpeg", "png",
                  "doc", "docx", "ppt", "pptx", "xls", "xlsx");

          for (MultipartFile file : attachments) {

              if (file == null || file.isEmpty()) {
                  continue;
              }

              if (file.getSize() > 5 * 1024 * 1024) {
                  throw new IllegalArgumentException(
                          "File size must not exceed 5MB.");
              }

              totalSize += file.getSize();

              if (totalSize > 10 * 1024 * 1024) {
                  throw new IllegalArgumentException(
                          "Total file size must not exceed 10MB.");
              }

              String originalName = file.getOriginalFilename();

              if (originalName == null || originalName.trim().isEmpty()) {
                  throw new IllegalArgumentException(
                          "Invalid filename.");
              }

              originalName = Paths.get(originalName)
                      .getFileName().toString();

              int dotIndex = originalName.lastIndexOf(".");

              if (dotIndex < 0) {
                  throw new IllegalArgumentException(
                          "Invalid file extension.");
              }

              String extension = originalName
                      .substring(dotIndex + 1).toLowerCase();

              if (!allowedExtensions.contains(extension)) {
                  throw new IllegalArgumentException(
                          "File type is not allowed.");
              }

              // Generate unique filename
              String newFileName =
                      UUID.randomUUID().toString() + "." + extension;

              Path filePath =
                      uploadDirectory.resolve(newFileName);

              // Save physical file
              try (java.io.InputStream inputStream =
                           file.getInputStream()) {

                  Files.copy(inputStream, filePath);
              }

              uploadedFiles.add(filePath);

              // Prepare attachment entity
              AssignmentAttachmentEntity attachment =
                      new AssignmentAttachmentEntity();

              attachment.setAttachmentId(
                      UUID.randomUUID().toString());

              attachment.setAttachmentType(
                      AssignmentAttachmentEntity.AttachmentType.FILE);

              attachment.setAttachmentName(originalName);

              attachment.setAttachmentUrl(
                      "/uploads/assignments/" + newFileName);

              attachment.setCreatedAt(LocalDateTime.now());

              newAttachments.add(attachment);
          }
      }

      // 8. Add new LINK attachments
      if (linkUrls != null) {

          for (int i = 0; i < linkUrls.size(); i++) {

              String url = linkUrls.get(i);

              if (url == null || url.trim().isEmpty()) {
                  continue;
              }

              url = url.trim();

              if (!url.startsWith("https://")
                      && !url.startsWith("http://")) {

                  throw new IllegalArgumentException(
                          "Invalid link URL.");
              }

              String linkName = "Link";

              if (linkNames != null
                      && i < linkNames.size()
                      && linkNames.get(i) != null
                      && !linkNames.get(i).trim().isEmpty()) {

                  linkName = linkNames.get(i).trim();
              }

              AssignmentAttachmentEntity attachment =
                      new AssignmentAttachmentEntity();

              attachment.setAttachmentId(
                      UUID.randomUUID().toString());

              attachment.setAttachmentType(
                      AssignmentAttachmentEntity.AttachmentType.LINK);

              attachment.setAttachmentName(linkName);

              attachment.setAttachmentUrl(url);

              attachment.setCreatedAt(LocalDateTime.now());

              newAttachments.add(attachment);
          }
      }

      // 9. Update assignment information
      assignmentService.updateAssignment(dto);

      // 10. Update attachment records
      List<String> deletedFilePaths =
              attachmentService.updateAttachments(
                      assignmentId,
                      userId,
                      removeAttachmentIds,
                      newAttachments);

      if (deletedFilePaths == null) {
          throw new IllegalArgumentException(
                  "Unable to update attachments.");
      }

      // 11. Delete old physical files
      for (String filePath : deletedFilePaths) {

          if (filePath == null || filePath.trim().isEmpty()) {
              continue;
          }

          Path oldFile = uploadDirectory
                  .resolve(Paths.get(filePath).getFileName())
                  .normalize();

          if (oldFile.startsWith(uploadDirectory.normalize())) {
              Files.deleteIfExists(oldFile);
          }
      }

  } catch (Exception e) {

      // Remove newly uploaded physical files if update fails
      for (Path path : uploadedFiles) {
          try {
              Files.deleteIfExists(path);
          } catch (IOException ex) {
              ex.printStackTrace();
          }
      }

      e.printStackTrace();

      return "redirect:/classroom/" + classroomId + "/classwork";
  }

  return "redirect:/classroom/" + classroomId + "/classwork";
}
    // Delete Assignment
    @PostMapping("/delete")
    public String deleteAssignment(
            @RequestParam("assignmentId") String assignmentId,
            @RequestParam("classroomId") String classroomId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageAssignment(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Check assignment belongs to this classroom
        AssignmentDTO existingAssignment =
                assignmentService.getByAssignmentId(assignmentId);

        if (existingAssignment == null
                || !classroomId.equals(existingAssignment.getClassroomId())) {
            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 4. Delete assignment (Soft Delete)
        assignmentService.deleteAssignment(assignmentId);

        return "redirect:/classroom/" + classroomId + "/classwork";
    }
 // Upload Assignment Attachments
    @PostMapping("/attachment/upload")
    public String uploadAssignmentAttachments(
            @RequestParam("assignmentId") String assignmentId,
            @RequestParam("classroomId") String classroomId,
            @RequestParam(value = "attachments", required = false)
            MultipartFile[] attachments,
            @RequestParam(value = "linkNames", required = false)
            List<String> linkNames,
            @RequestParam(value = "linkUrls", required = false)
            List<String> linkUrls,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        String userId = loginUser.getUserId();

        // 2. Check classroom permission
        if (!canManageAssignment(classroomId, userId)) {
            return "redirect:/dashboard";
        }

        // 3. Check assignment
        AssignmentDTO assignment =
                assignmentService.getByAssignmentId(assignmentId);

        if (assignment == null
                || !classroomId.equals(assignment.getClassroomId())
                || !userId.equals(assignment.getUserId())) {

            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        List<AssignmentAttachmentEntity> attachmentList =
                new ArrayList<>();

        List<Path> uploadedFiles = new ArrayList<>();

        // 4. Upload directory
        Path uploadDirectory = Paths.get(
                "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/assignments");

        try {

            Files.createDirectories(uploadDirectory);

            // 5. Upload FILE attachments
            if (attachments != null) {

                long totalSize = 0;

                for (MultipartFile file : attachments) {

                    if (file == null || file.isEmpty()) {
                        continue;
                    }

                    // Maximum 5MB per file
                    if (file.getSize() > 5 * 1024 * 1024) {
                        throw new IllegalArgumentException(
                                "File size must not exceed 5MB.");
                    }

                    totalSize += file.getSize();

                    // Maximum 10MB total
                    if (totalSize > 10 * 1024 * 1024) {
                        throw new IllegalArgumentException(
                                "Total file size must not exceed 10MB.");
                    }

                    // Get original filename
                    String originalName = Paths.get(
                            file.getOriginalFilename())
                            .getFileName().toString();

                    // Get extension
                    int dotIndex = originalName.lastIndexOf(".");

                    if (dotIndex < 0) {
                        throw new IllegalArgumentException(
                                "Invalid file extension.");
                    }

                    String extension =
                            originalName.substring(dotIndex + 1)
                                    .toLowerCase();

                    // Allowed extensions
                    List<String> allowedExtensions =Arrays.asList(
                    	    "txt", "pdf", "jpg", "jpeg",
                    	    "png", "doc", "docx",
                    	    "ppt", "pptx", "xls", "xlsx");

                    if (!allowedExtensions.contains(extension)) {
                        throw new IllegalArgumentException(
                                "File type is not allowed.");
                    }

                    // Generate unique filename
                    String newFileName =
                            UUID.randomUUID().toString()
                                    + "." + extension;

                    Path filePath =
                            uploadDirectory.resolve(newFileName);

                    Files.copy(file.getInputStream(), filePath);

                    uploadedFiles.add(filePath);

                    // Prepare Attachment Entity
                    AssignmentAttachmentEntity attachment =
                            new AssignmentAttachmentEntity();

                    attachment.setAttachmentId(
                            UUID.randomUUID().toString());

                    attachment.setAttachmentType(
                            AssignmentAttachmentEntity.AttachmentType.FILE);

                    attachment.setAttachmentName(originalName);

                    attachment.setAttachmentUrl(
                            "/uploads/assignments/" + newFileName);

                    attachment.setCreatedAt(LocalDateTime.now());

                    attachmentList.add(attachment);
                }
            }

            // 6. Add LINK attachments
            if (linkUrls != null) {

                for (int i = 0; i < linkUrls.size(); i++) {

                    String url = linkUrls.get(i);

                    if (url == null || url.trim().isEmpty()) {
                        continue;
                    }

                    url = url.trim();

                    if (!url.startsWith("https://")
                            && !url.startsWith("http://")) {

                        throw new IllegalArgumentException(
                                "Invalid link URL.");
                    }

                    String linkName = "Link";

                    if (linkNames != null
                            && i < linkNames.size()
                            && linkNames.get(i) != null
                            && !linkNames.get(i).trim().isEmpty()) {

                        linkName = linkNames.get(i).trim();
                    }

                    AssignmentAttachmentEntity attachment =
                            new AssignmentAttachmentEntity();

                    attachment.setAttachmentId(
                            UUID.randomUUID().toString());

                    attachment.setAttachmentType(
                            AssignmentAttachmentEntity.AttachmentType.LINK);

                    attachment.setAttachmentName(linkName);

                    attachment.setAttachmentUrl(url);

                    attachment.setCreatedAt(LocalDateTime.now());

                    attachmentList.add(attachment);
                }
            }

            // 7. Save attachment records
            attachmentService.createAssignmentAttachments(
                    assignmentId, attachmentList);

        } catch (Exception e) {

            // Remove uploaded physical files if saving fails
            for (Path path : uploadedFiles) {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        return "redirect:/classroom/" + classroomId + "/classwork";
    }
 // Update Assignment Attachments
    @PostMapping("/attachment/update")
    public String updateAssignmentAttachments(
            @RequestParam("assignmentId") String assignmentId,
            @RequestParam("classroomId") String classroomId,

            @RequestParam(value = "removeAttachmentIds", required = false)
            List<String> removeAttachmentIds,

            @RequestParam(value = "attachments", required = false)
            MultipartFile[] attachments,

            @RequestParam(value = "linkNames", required = false)
            List<String> linkNames,

            @RequestParam(value = "linkUrls", required = false)
            List<String> linkUrls,

            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        String userId = loginUser.getUserId();

        // 2. Check classroom permission
        if (!canManageAssignment(classroomId, userId)) {
            return "redirect:/dashboard";
        }

        // 3. Check assignment
        AssignmentDTO assignment =
                assignmentService.getByAssignmentId(assignmentId);

        if (assignment == null
                || !classroomId.equals(assignment.getClassroomId())
                || !userId.equals(assignment.getUserId())) {

            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        List<AssignmentAttachmentEntity> newAttachments =
                new ArrayList<>();

        List<Path> uploadedFiles = new ArrayList<>();

        Path uploadDirectory = Paths.get(
                "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/assignments");

        try {

            Files.createDirectories(uploadDirectory);

            // 4. Upload new FILE attachments
            if (attachments != null) {

                long totalSize = 0;

                for (MultipartFile file : attachments) {

                    if (file == null || file.isEmpty()) {
                        continue;
                    }

                    if (file.getSize() > 5 * 1024 * 1024) {
                        throw new IllegalArgumentException(
                                "File size must not exceed 5MB.");
                    }

                    totalSize += file.getSize();

                    if (totalSize > 10 * 1024 * 1024) {
                        throw new IllegalArgumentException(
                                "Total file size must not exceed 10MB.");
                    }

                    String originalName = Paths.get(
                            file.getOriginalFilename())
                            .getFileName().toString();

                    int dotIndex = originalName.lastIndexOf(".");

                    if (dotIndex < 0) {
                        throw new IllegalArgumentException(
                                "Invalid file extension.");
                    }

                    String extension =
                            originalName.substring(dotIndex + 1)
                                    .toLowerCase();

                    List<String> allowedExtensions = Arrays.asList(
                    	    "txt", "pdf", "jpg", "jpeg",
                    	    "png", "doc", "docx",
                    	    "ppt", "pptx", "xls", "xlsx");

                    if (!allowedExtensions.contains(extension)) {
                        throw new IllegalArgumentException(
                                "File type is not allowed.");
                    }

                    String newFileName =
                            UUID.randomUUID().toString()
                                    + "." + extension;

                    Path filePath =
                            uploadDirectory.resolve(newFileName);

                    Files.copy(file.getInputStream(), filePath);

                    uploadedFiles.add(filePath);

                    AssignmentAttachmentEntity attachment =
                            new AssignmentAttachmentEntity();

                    attachment.setAttachmentId(
                            UUID.randomUUID().toString());

                    attachment.setAttachmentType(
                            AssignmentAttachmentEntity.AttachmentType.FILE);

                    attachment.setAttachmentName(originalName);

                    attachment.setAttachmentUrl(
                            "/uploads/assignments/" + newFileName);

                    attachment.setCreatedAt(LocalDateTime.now());

                    newAttachments.add(attachment);
                }
            }

            // 5. Add new LINK attachments
            if (linkUrls != null) {

                for (int i = 0; i < linkUrls.size(); i++) {

                    String url = linkUrls.get(i);

                    if (url == null || url.trim().isEmpty()) {
                        continue;
                    }

                    url = url.trim();

                    if (!url.startsWith("https://")
                            && !url.startsWith("http://")) {

                        throw new IllegalArgumentException(
                                "Invalid link URL.");
                    }

                    String linkName = "Link";

                    if (linkNames != null
                            && i < linkNames.size()
                            && linkNames.get(i) != null
                            && !linkNames.get(i).trim().isEmpty()) {

                        linkName = linkNames.get(i).trim();
                    }

                    AssignmentAttachmentEntity attachment =
                            new AssignmentAttachmentEntity();

                    attachment.setAttachmentId(
                            UUID.randomUUID().toString());

                    attachment.setAttachmentType(
                            AssignmentAttachmentEntity.AttachmentType.LINK);

                    attachment.setAttachmentName(linkName);

                    attachment.setAttachmentUrl(url);

                    attachment.setCreatedAt(LocalDateTime.now());

                    newAttachments.add(attachment);
                }
            }

            // 6. Update attachment records
            List<String> deletedFilePaths =
                    attachmentService.updateAttachments(
                            assignmentId,
                            userId,
                            removeAttachmentIds,
                            newAttachments);

            if (deletedFilePaths == null) {
                throw new IllegalArgumentException(
                        "Unable to update attachments.");
            }

            // 7. Delete old physical files
            for (String filePath : deletedFilePaths) {

                if (filePath == null || filePath.trim().isEmpty()) {
                    continue;
                }

                Path oldFile = uploadDirectory
                        .resolve(Paths.get(filePath).getFileName())
                        .normalize();

                if (oldFile.startsWith(uploadDirectory.normalize())) {
                    Files.deleteIfExists(oldFile);
                }
            }

        } catch (Exception e) {

            // Delete newly uploaded files if update fails
            for (Path path : uploadedFiles) {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        return "redirect:/classroom/" + classroomId + "/classwork";
    }
 // Delete Assignment Attachment
    @PostMapping("/attachment/delete")
    public String deleteAssignmentAttachment(
            @RequestParam("assignmentId") String assignmentId,
            @RequestParam("classroomId") String classroomId,
            @RequestParam("attachmentId") String attachmentId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        String userId = loginUser.getUserId();

        // 2. Check classroom permission
        if (!canManageAssignment(classroomId, userId)) {
            return "redirect:/dashboard";
        }

        // 3. Check assignment
        AssignmentDTO assignment =
                assignmentService.getByAssignmentId(assignmentId);

        if (assignment == null
                || !classroomId.equals(assignment.getClassroomId())
                || !userId.equals(assignment.getUserId())) {

            return "redirect:/classroom/" + classroomId + "/classwork";
        }

        // 4. Delete attachment record
        String filePath = attachmentService.deleteAttachment(
                assignmentId,
                attachmentId,
                userId);

        if (filePath == null) {
            // null means either LINK deleted or deletion failed.
            // Check whether attachment still exists.
            AssignmentAttachmentEntity attachment =
                    attachmentService.getAttachmentById(attachmentId);

            if (attachment != null) {
                return "redirect:/classroom/" + classroomId + "/classwork";
            }
        }

        // 5. Delete physical file (FILE only)
        if (filePath != null && !filePath.trim().isEmpty()) {

            Path uploadDirectory = Paths.get(
                    "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/assignments")
                    .toAbsolutePath().normalize();

            Path oldFile = uploadDirectory
                    .resolve(Paths.get(filePath).getFileName())
                    .normalize();

            try {
                if (oldFile.startsWith(uploadDirectory)) {
                    Files.deleteIfExists(oldFile);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return "redirect:/classroom/" + classroomId + "/classwork";
    }
 // Get Existing Assignment Attachments
    @GetMapping("/attachments/{assignmentId}")
    @ResponseBody
    public List<AssignmentAttachmentDTO> getAssignmentAttachments(
            @PathVariable("assignmentId") String assignmentId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return new ArrayList<>();
        }

        // 2. Get assignment
        AssignmentDTO assignment =
                assignmentService.getByAssignmentId(assignmentId);

        if (assignment == null) {
            return new ArrayList<>();
        }

        // 3. Check classroom permission
        if (!canManageAssignment(
                assignment.getClassroomId(),
                loginUser.getUserId())) {

            return new ArrayList<>();
        }

        // 4. Get existing attachments
        return attachmentService.getAttachmentsByAssignmentId(
                assignmentId);
    }
 // Student Assignment List
    @GetMapping("/student/list/{classroomId}")
    public String viewStudentAssignmentList(
            @PathVariable("classroomId") String classroomId,
            @RequestParam(value = "tab", defaultValue = "assigned") String tab,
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
                        classroomId,
                        loginUser.getUserId());

        if (member == null
                || !"STUDENT".equals(member.getMemberRole())) {
            return "redirect:/dashboard";
        }

        // 3. Get all active classroom assignments
        List<AssignmentDTO> assignments =
                assignmentService.getStudentAssignmentsByClassroomId(
                        classroomId);

        // 4. Get this student's submissions
        List<AssignmentSubmissionDTO> submissions =
                submissionService.getStudentSubmissionsByClassroom(
                        classroomId,
                        loginUser.getUserId());

        // 5. Map submissions by assignment ID
        Map<String, AssignmentSubmissionDTO> submissionMap =
                new HashMap<>();

        for (AssignmentSubmissionDTO submission : submissions) {
            submissionMap.put(
                    submission.getAssignmentId(),
                    submission);
        }

        // 6. Prepare three assignment lists
        List<AssignmentDTO> assignedAssignments = new ArrayList<>();
        List<AssignmentDTO> missingAssignments = new ArrayList<>();
        List<AssignmentDTO> doneAssignments = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();

        for (AssignmentDTO assignment : assignments) {

            AssignmentSubmissionDTO submission =
                    submissionMap.get(assignment.getAssignmentId());

            String status = submission == null
                    ? "DRAFT"
                    : submission.getStatus();

            // Done: TURNED_IN or RETURNED
            if ("TURNED_IN".equals(status)
                    || "RETURNED".equals(status)) {

                doneAssignments.add(assignment);

            } else {

                // Missing: Due date has passed
                if (assignment.getDueDate() != null
                        && !assignment.getDueDate().isAfter(now)) {

                    missingAssignments.add(assignment);

                } else {

                    // Assigned: Not yet due
                    assignedAssignments.add(assignment);
                }
            }
        }

        // 7. Validate selected tab
        if (!"assigned".equals(tab)
                && !"missing".equals(tab)
                && !"done".equals(tab)) {

            tab = "assigned";
        }

        // 8. Add data to model
        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        model.addAttribute("assignedAssignments", assignedAssignments);
        model.addAttribute("missingAssignments", missingAssignments);
        model.addAttribute("doneAssignments", doneAssignments);

        model.addAttribute("activeTab", tab);

        return "student/assignment-list";
    }
}
