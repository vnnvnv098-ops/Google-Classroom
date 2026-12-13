
package com.spring.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.spring.dto.AnnouncementDTO;
import com.spring.dto.UserDTO;
import com.spring.entity.AnnouncementAttachmentEntity;
import com.spring.entity.AnnouncementEntity;
import com.spring.entity.ClassMemberEntity;
import com.spring.service.AnnouncementService;
import com.spring.service.ClassMemberService;

import lombok.RequiredArgsConstructor;
import javax.servlet.ServletContext;
import org.springframework.beans.factory.annotation.Autowired;

@RequiredArgsConstructor
@Controller
@RequestMapping("/announcement")
public class AnnouncementController {


    private final AnnouncementService announcementService;
    private final ClassMemberService classMemberService;

    @PostMapping("/create")
    public String createAnnouncement(
            @RequestParam("classroomId") String classroomId,
            @RequestParam("title") String title,
            @RequestParam("content") String content,
            @RequestParam(value = "attachments", required = false)
            MultipartFile[] attachments,
            HttpSession session
            ) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom membership and teacher role
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, loginUser.getUserId());

        if (member == null ||
                (!"TEACHER".equals(member.getMemberRole()) &&
                 !"STUDENT".equals(member.getMemberRole()))) {

            return "redirect:/dashboard";
        }
        // 3. Validate announcement information
        if (title == null || title.trim().isEmpty()
                || content == null || content.trim().isEmpty()) {

            return "redirect:/classroom/" + classroomId;
        }

        // 4. Validate attachments
        if (attachments != null) {

            long totalSize = 0;

            for (MultipartFile file : attachments) {

                if (file == null || file.isEmpty()) {
                    continue;
                }

                // Maximum 5 MB per file
                if (file.getSize() > 5 * 1024 * 1024) {
                    return "redirect:/classroom/" + classroomId;
                }

                totalSize += file.getSize();

                // Maximum 10 MB for all files
                if (totalSize > 10 * 1024 * 1024) {
                    return "redirect:/classroom/" + classroomId;
                }

                String fileName = file.getOriginalFilename();

                if (fileName == null || !fileName.contains(".")) {
                    return "redirect:/classroom/" + classroomId;
                }

                String extension = fileName.substring(
                        fileName.lastIndexOf(".") + 1
                ).toLowerCase();

                boolean allowed = extension.matches(
                        "txt|pdf|jpg|jpeg|png|doc|docx|ppt|pptx|xls|xlsx"
                );

                if (!allowed) {
                    return "redirect:/classroom/" + classroomId;
                }
            }
        }

        // 5. Create announcement entity
        AnnouncementEntity announcement =
                new AnnouncementEntity();

        announcement.setAnnouncementId(
                UUID.randomUUID().toString());

        announcement.setTitle(title.trim());
        announcement.setContent(content.trim());
        announcement.setCreatedAt(LocalDateTime.now());
        announcement.setClassroom(member.getClassroom());
        announcement.setUser(member.getUser());

     // 6. Prepare attachment list and uploaded file list

        List<AnnouncementAttachmentEntity> attachmentList =
                new ArrayList<>();

        List<Path> uploadedFiles = new ArrayList<>();

        String uploadPath =
                "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/announcements";

        Path uploadDirectory = Paths.get(uploadPath);

        try {
            Files.createDirectories(uploadDirectory);

        } catch (IOException e) {
            e.printStackTrace();
            return "redirect:/classroom/" + classroomId;
        }
      

        try {

            // 7. Upload attachment files
            if (attachments != null) {

                for (MultipartFile file : attachments) {

                    if (file == null || file.isEmpty()) {
                        continue;
                    }

                    String originalFileName =
                            file.getOriginalFilename();

                    String safeFileName =
                            originalFileName.replace("\\", "/");

                    safeFileName = safeFileName.substring(
                            safeFileName.lastIndexOf("/") + 1);

                    String extension = safeFileName.substring(
                            safeFileName.lastIndexOf("."));

                    String newFileName =
                            UUID.randomUUID().toString() + extension;

                    Path filePath =
                            Paths.get(uploadPath, newFileName);

                    Files.copy(file.getInputStream(), filePath);

                    uploadedFiles.add(filePath);

                    // 8. Create attachment entity
                    AnnouncementAttachmentEntity attachment =
                            new AnnouncementAttachmentEntity();

                    attachment.setAttachmentId(
                            UUID.randomUUID().toString());

                    attachment.setFileName(safeFileName);

                    attachment.setFilePath(
                            "/uploads/announcements/" + newFileName);

                    attachment.setFileType(file.getContentType());
                    attachment.setFileSize(file.getSize());
                    attachment.setUploadedAt(LocalDateTime.now());
                    attachment.setAnnouncement(announcement);

                    attachmentList.add(attachment);
                }
            }

            // 9. Save announcement and attachments together
            announcementService.createAnnouncementWithAttachments(
                    announcement, attachmentList);

        } catch (Exception e) {

            e.printStackTrace();

            // 10. Delete uploaded files if saving fails
            for (Path uploadedFile : uploadedFiles) {

                try {
                    Files.deleteIfExists(uploadedFile);

                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

            return "redirect:/classroom/" + classroomId;
        }

        // 11. Redirect to classroom
        return "redirect:/classroom/" + classroomId;
    }

@PostMapping("/update")
public String updateAnnouncement(
        @RequestParam("announcementId") String announcementId,
        @RequestParam("classroomId") String classroomId,
        @RequestParam("title") String title,
        @RequestParam("content") String content,
        @RequestParam(value = "attachments", required = false)
        MultipartFile[] attachments,
        @RequestParam(value = "removeAttachmentIds", required = false)
        String[] removeAttachmentIds,
        HttpSession session) {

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

    if (member == null ||
            (!"TEACHER".equals(member.getMemberRole()) &&
             !"STUDENT".equals(member.getMemberRole()))) {

        return "redirect:/dashboard";
    }

    // 3. Validate title and content
    if (title == null || title.trim().isEmpty()
            || content == null || content.trim().isEmpty()) {

        return "redirect:/classroom/" + classroomId;
    }

    // 4. Validate attachments
    long totalSize = 0;

    if (attachments != null) {

        for (MultipartFile file : attachments) {

            if (file == null || file.isEmpty()) {
                continue;
            }

            if (file.getSize() > 5 * 1024 * 1024) {
                return "redirect:/classroom/" + classroomId;
            }

            totalSize += file.getSize();

            if (totalSize > 10 * 1024 * 1024) {
                return "redirect:/classroom/" + classroomId;
            }

            String fileName = file.getOriginalFilename();

            if (fileName == null || !fileName.contains(".")) {
                return "redirect:/classroom/" + classroomId;
            }

            String extension = fileName.substring(
                    fileName.lastIndexOf(".") + 1
            ).toLowerCase();

            boolean allowed = extension.matches(
                    "txt|pdf|jpg|jpeg|png|doc|docx|ppt|pptx|xls|xlsx"
            );

            if (!allowed) {
                return "redirect:/classroom/" + classroomId;
            }
        }
    }

    // 5. Update announcement information

 // 5. Prepare Announcement DTO
 AnnouncementDTO announcementDTO = new AnnouncementDTO();

 announcementDTO.setAnnouncementId(announcementId);
 announcementDTO.setClassroomId(classroomId);
 announcementDTO.setUserId(loginUser.getUserId());
 announcementDTO.setTitle(title.trim());
 announcementDTO.setContent(content.trim());

 // 6. Update announcement information
 boolean updated =
         announcementService.updateAnnouncement(announcementDTO);

 if (!updated) {
     return "redirect:/classroom/" + classroomId;
 }


  

    // 6. Prepare upload directory
    String uploadPath =
            "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/announcements";

    Path uploadDirectory = Paths.get(uploadPath)
            .toAbsolutePath()
            .normalize();

    List<Path> uploadedFiles = new ArrayList<>();

    List<AnnouncementAttachmentEntity> attachmentList =
            new ArrayList<>();

    try {

        Files.createDirectories(uploadDirectory);

        // 7. Upload new attachments
        if (attachments != null) {

            for (MultipartFile file : attachments) {

                if (file == null || file.isEmpty()) {
                    continue;
                }

                String originalFileName =
                        file.getOriginalFilename();

                String safeFileName =
                        originalFileName.replace("\\", "/");

                safeFileName = safeFileName.substring(
                        safeFileName.lastIndexOf("/") + 1);

                String extension = safeFileName.substring(
                        safeFileName.lastIndexOf("."));

                String newFileName =
                        UUID.randomUUID().toString() + extension;

                Path filePath =
                        uploadDirectory.resolve(newFileName)
                                .normalize();

                Files.copy(file.getInputStream(), filePath);

                uploadedFiles.add(filePath);

                // 8. Create attachment entity
                AnnouncementAttachmentEntity attachment =
                        new AnnouncementAttachmentEntity();

                attachment.setAttachmentId(
                        UUID.randomUUID().toString());

                attachment.setFileName(safeFileName);

                attachment.setFilePath(
                        "/uploads/announcements/" + newFileName);

                attachment.setFileType(file.getContentType());
                attachment.setFileSize(file.getSize());
                attachment.setUploadedAt(LocalDateTime.now());

                attachmentList.add(attachment);
            }
        }

        // 9. Save new attachments
        announcementService.addAnnouncementAttachments(
                announcementId,
                attachmentList);

    } catch (Exception e) {

        e.printStackTrace();

        // Cleanup newly uploaded files
        for (Path uploadedFile : uploadedFiles) {

            try {
                Files.deleteIfExists(uploadedFile);

            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }

        return "redirect:/classroom/" + classroomId;
    }

    // 10. Delete selected old attachments
    if (removeAttachmentIds != null) {

        for (String attachmentId : removeAttachmentIds) {

            String filePath =
                    announcementService.deleteAttachment(
                            announcementId,
                            attachmentId,
                            loginUser.getUserId());

            if (filePath != null) {

                try {

                    Path fileToDelete =
                            uploadDirectory.resolve(
                                    Paths.get(filePath).getFileName())
                                    .normalize();

                    // Prevent deleting files outside upload directory
                    if (fileToDelete.startsWith(uploadDirectory)) {
                        Files.deleteIfExists(fileToDelete);
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // 11. Redirect to classroom
    return "redirect:/classroom/" + classroomId;
}
@PostMapping("/delete")
public String deleteAnnouncement(
        @RequestParam("announcementId") String announcementId,
        @RequestParam("classroomId") String classroomId,
        HttpSession session) {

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

    if (member == null ||
            (!"TEACHER".equals(member.getMemberRole()) &&
             !"STUDENT".equals(member.getMemberRole()))) {

        return "redirect:/dashboard";
    }

    // 3. Delete announcement and get attachment file paths
    List<String> filePaths =
            announcementService.deleteAnnouncement(
                    announcementId,
                    classroomId,
                    loginUser.getUserId());

    if (filePaths == null) {
        return "redirect:/classroom/" + classroomId;
    }

    // 4. Delete physical attachment files
    String uploadPath =
            "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/announcements";

    Path uploadDirectory = Paths.get(uploadPath)
            .toAbsolutePath()
            .normalize();

    for (String filePath : filePaths) {

        if (filePath == null || filePath.trim().isEmpty()) {
            continue;
        }

        try {
            Path fileName = Paths.get(filePath).getFileName();

            if (fileName == null) {
                continue;
            }

            Path fileToDelete =
                    uploadDirectory.resolve(fileName).normalize();

            // Prevent deleting files outside upload directory
            if (fileToDelete.startsWith(uploadDirectory)
                    && !fileToDelete.equals(uploadDirectory)) {

                Files.deleteIfExists(fileToDelete);
            }

        } catch (IOException | RuntimeException e) {
            e.printStackTrace();
        }
    }

    // 5. Redirect to classroom
    return "redirect:/classroom/" + classroomId;
}
}
