
package com.spring.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.dto.MaterialDTO;
import com.spring.dto.MaterialAttachmentDTO;
import com.spring.dto.UserDTO;
import com.spring.service.MaterialService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/material")
public class MaterialController {

    private final MaterialService materialService;

    // ================= CREATE MATERIAL =================

    @PostMapping("/create")
    public String createMaterial(

            @RequestParam("classroomId") String classroomId,

            @RequestParam("title") String title,

            @RequestParam(value = "description", required = false)
            String description,

            @RequestParam(value = "topicId", required = false)
            String topicId,

            @RequestParam(value = "files", required = false)
            MultipartFile[] files,

            @RequestParam(value = "youtubeUrls", required = false)
            String[] youtubeUrls,

            @RequestParam(value = "linkUrls", required = false)
            String[] linkUrls,

            HttpSession session,
            RedirectAttributes redirectAttributes) {

        // 1. Check login
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Validate material information
        if (classroomId == null || classroomId.trim().isEmpty()
        		|| title == null || title.trim().isEmpty()
        		|| title.trim().length() > 225) {

            redirectAttributes.addFlashAttribute(
                    "error", "Please enter material title.");

            return "redirect:/classroom/" + classroomId + "/classwork";        }

        // 3. Validate uploaded files
        String validationError = validateFiles(files);

        if (validationError != null) {

            redirectAttributes.addFlashAttribute(
                    "error", validationError);

            return "redirect:/classroom/" + classroomId;
        }

        try {

            // 4. Prepare Material DTO
            MaterialDTO dto = new MaterialDTO();

            dto.setMaterialId(UUID.randomUUID().toString());
            dto.setClassroomId(classroomId);
            dto.setTitle(title.trim());
            dto.setDescription(description);
            dto.setTopicId(topicId);

            // 5. Prepare attachment DTO list
            dto.setAttachments(
                    buildAttachments(files, youtubeUrls, linkUrls));

            
            System.out.println("========== MATERIAL POST START ==========");

            System.out.println("Classroom ID: " + classroomId);
            System.out.println("Title: " + title);

            System.out.println("Files count: "
                    + (files == null ? 0 : files.length));

            System.out.println("YouTube URLs: "
                    + (youtubeUrls == null ? 0 : youtubeUrls.length));

            System.out.println("Link URLs: "
                    + (linkUrls == null ? 0 : linkUrls.length));
            
            
            // 6. Save material
            materialService.createMaterial(
                    dto, loginUser.getUserId());

            redirectAttributes.addFlashAttribute(
                    "success", "Material created successfully!");

        } catch (RuntimeException e) {

            e.printStackTrace();

            redirectAttributes.addFlashAttribute(
                "error", e.getMessage()
            );
        }
        return "redirect:/classroom/" + classroomId;
    }

    // ================= UPDATE MATERIAL =================

    @PostMapping("/update")
    public String updateMaterial(

            @RequestParam("materialId") String materialId,

            @RequestParam("classroomId") String classroomId,

            @RequestParam("title") String title,

            @RequestParam(value = "description", required = false)
            String description,

            @RequestParam(value = "topicId", required = false)
            String topicId,

            @RequestParam(value = "files", required = false)
            MultipartFile[] files,

            @RequestParam(value = "youtubeUrls", required = false)
            String[] youtubeUrls,

            @RequestParam(value = "linkUrls", required = false)
            String[] linkUrls,

            @RequestParam(value = "removeAttachmentIds", required = false)
            String[] removeAttachmentIds,

            HttpSession session,
            RedirectAttributes redirectAttributes) {

        // 1. Check login
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Validate material information
        if (materialId == null || materialId.trim().isEmpty()
                || classroomId == null || classroomId.trim().isEmpty()
                || title == null || title.trim().isEmpty()) {

            return "redirect:/classroom/" + classroomId;
        }

        // 3. Validate files
        String validationError = validateFiles(files);

        if (validationError != null) {

            redirectAttributes.addFlashAttribute(
                    "error", validationError);

            return "redirect:/classroom/" + classroomId;
        }

        try {

            // 4. Prepare Material DTO
            MaterialDTO dto = new MaterialDTO();

            dto.setMaterialId(materialId);
            dto.setClassroomId(classroomId);
            dto.setTitle(title.trim());
            dto.setDescription(description);
            dto.setTopicId(topicId);

            // 5. Prepare new attachments
            dto.setAttachments(
                    buildAttachments(files, youtubeUrls, linkUrls));

            // 6. Prepare attachment IDs to remove
            List<String> removeIds = new ArrayList<>();

            if (removeAttachmentIds != null) {

                for (String id : removeAttachmentIds) {

                    if (id != null && !id.trim().isEmpty()) {
                        removeIds.add(id);
                    }
                }
            }

            dto.setRemoveAttachmentIds(removeIds);

            // 7. Update material
            Integer result = materialService.updateMaterial(
                    dto, loginUser.getUserId());

            if (result != null && result > 0) {

                redirectAttributes.addFlashAttribute(
                        "success", "Material updated successfully!");

            } else {

                redirectAttributes.addFlashAttribute(
                        "error", "Material not found.");
            }

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/classroom/" + classroomId;
    }

    // ================= DELETE MATERIAL =================

    @PostMapping("/delete")
    public String deleteMaterial(

            @RequestParam("materialId") String materialId,

            @RequestParam("classroomId") String classroomId,

            HttpSession session,
            RedirectAttributes redirectAttributes) {

        // 1. Check login
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {

            // 2. Delete material
            Integer result = materialService.deleteMaterial(
                    materialId, loginUser.getUserId());

            if (result != null && result > 0) {

                redirectAttributes.addFlashAttribute(
                        "success", "Material deleted successfully!");

            } else {

                redirectAttributes.addFlashAttribute(
                        "error", "Material not found.");
            }

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/classroom/" + classroomId;
    }

    // ================= BUILD ATTACHMENTS =================

    private List<MaterialAttachmentDTO> buildAttachments(
            MultipartFile[] files,
            String[] youtubeUrls,
            String[] linkUrls) {

        List<MaterialAttachmentDTO> attachments =
                new ArrayList<>();

        // FILE attachments
        if (files != null) {

            for (MultipartFile file : files) {

                if (file == null || file.isEmpty()) {
                    continue;
                }

                MaterialAttachmentDTO dto =
                        new MaterialAttachmentDTO();

                dto.setAttachmentId(UUID.randomUUID().toString());
                dto.setAttachmentType("FILE");
                dto.setAttachmentName(file.getOriginalFilename());
                dto.setFile(file);

                attachments.add(dto);
            }
        }

        // YOUTUBE attachments
        if (youtubeUrls != null) {

            for (String url : youtubeUrls) {

                if (url == null || url.trim().isEmpty()) {
                    continue;
                }

                MaterialAttachmentDTO dto =
                        new MaterialAttachmentDTO();

                dto.setAttachmentId(UUID.randomUUID().toString());
                dto.setAttachmentType("YOUTUBE");
                dto.setAttachmentName("YouTube Video");
                dto.setAttachmentUrl(url.trim());

                attachments.add(dto);
            }
        }

        // LINK attachments
        if (linkUrls != null) {

            for (String url : linkUrls) {

                if (url == null || url.trim().isEmpty()) {
                    continue;
                }

                MaterialAttachmentDTO dto =
                        new MaterialAttachmentDTO();

                dto.setAttachmentId(UUID.randomUUID().toString());
                dto.setAttachmentType("LINK");
                dto.setAttachmentName(url.trim());
                dto.setAttachmentUrl(url.trim());

                attachments.add(dto);
            }
        }

        return attachments;
    }

    // ================= FILE VALIDATION =================

    private String validateFiles(MultipartFile[] files) {

        if (files == null) {
            return null;
        }

        long totalSize = 0;

        for (MultipartFile file : files) {

            if (file == null || file.isEmpty()) {
                continue;
            }

            // Maximum 5 MB per file
            if (file.getSize() > 5 * 1024 * 1024) {
                return "Each file must not exceed 5 MB.";
            }

            totalSize += file.getSize();

            // Maximum 10 MB total
            if (totalSize > 10 * 1024 * 1024) {
                return "Total attachment size must not exceed 10 MB.";
            }

            String fileName = file.getOriginalFilename();

            if (fileName == null || !fileName.contains(".")) {
                return "Invalid file name.";
            }

            String extension = fileName.substring(
                    fileName.lastIndexOf(".") + 1
            ).toLowerCase();

            boolean allowed = extension.matches(
                    "txt|pdf|jpg|jpeg|png|doc|docx|ppt|pptx|xls|xlsx"
            );

            if (!allowed) {
                return "Unsupported file type: " + extension;
            }
        }

        return null;
    }
}
