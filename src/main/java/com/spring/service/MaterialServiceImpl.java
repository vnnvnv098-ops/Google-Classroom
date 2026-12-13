
package com.spring.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.multipart.MultipartFile;

import com.spring.dto.MaterialDTO;
import com.spring.dto.MaterialAttachmentDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.entity.ClassroomEntity;
import com.spring.entity.MaterialEntity;
import com.spring.entity.MaterialAttachmentEntity;
import com.spring.entity.TopicEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.MaterialMapper;
import com.spring.repository.ClassroomRepository;
import com.spring.repository.MaterialAttachmentRepository;
import com.spring.repository.MaterialRepository;
import com.spring.repository.TopicRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class MaterialServiceImpl implements MaterialService {

    private final MaterialRepository materialRepository;
    private final MaterialAttachmentRepository attachmentRepository;
    private final ClassroomRepository classroomRepository;
    private final TopicRepository topicRepository;
    private final UserRepository userRepository;
    private final ClassMemberService classMemberService;

    private static final String UPLOAD_FOLDER = "/uploads/materials";

    private static final String MATERIAL_UPLOAD_PATH =
            "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/materials";

    // ================= CREATE MATERIAL =================

    @Override
    public Integer createMaterial(MaterialDTO dto, String userId) {

        List<String> uploadedFiles = new ArrayList<>();

        try {

            ClassroomEntity classroom =
                    classroomRepository.getByClassroomId(dto.getClassroomId());

            if (classroom == null) {
                throw new IllegalArgumentException("Classroom not found.");
            }

            checkTeacherPermission(dto.getClassroomId(), userId, classroom);

            UserEntity user = userRepository.getByUserId(userId);

            if (user == null) {
                throw new IllegalArgumentException("User not found.");
            }

            TopicEntity topic = getTopic(dto.getTopicId(), dto.getClassroomId());

            MaterialEntity material = new MaterialEntity();

            material.setMaterialId(UUID.randomUUID().toString());
            material.setTitle(dto.getTitle());
            material.setDescription(dto.getDescription());
            material.setClassroom(classroom);
            material.setTopic(topic);
            material.setUser(user);

            materialRepository.saveMaterial(material);

            if (dto.getAttachments() != null) {

                for (MaterialAttachmentDTO attachmentDTO : dto.getAttachments()) {

                    MaterialAttachmentEntity attachment =
                            createAttachment(attachmentDTO, material, uploadedFiles);

                    attachmentRepository.saveAttachment(attachment);
                    material.getAttachments().add(attachment);
                }
            }

            return 1;

        } catch (RuntimeException e) {

            deleteUploadedFiles(uploadedFiles);
            throw e;
        }
    }

    // ================= GET BY ID =================

    @Override
    @Transactional(readOnly = true)
    public MaterialDTO getByMaterialId(String materialId) {

        MaterialEntity material =
                materialRepository.getByMaterialId(materialId);

        return MaterialMapper.toDTO(material);
    }

    // ================= GET ALL =================

    @Override
    @Transactional(readOnly = true)
    public List<MaterialDTO> getAllMaterials() {

        return materialRepository.getAllMaterials()
                .stream()
                .map(MaterialMapper::toDTO)
                .collect(Collectors.toList());
    }

    // ================= GET BY CLASSROOM =================

    @Override
    @Transactional(readOnly = true)
    public List<MaterialDTO> getByClassroomId(String classroomId) {

        return materialRepository.getByClassroomId(classroomId)
                .stream()
                .map(MaterialMapper::toDTO)
                .collect(Collectors.toList());
    }

    // ================= GET BY TOPIC =================

    @Override
    @Transactional(readOnly = true)
    public List<MaterialDTO> getByTopicId(String topicId) {

        return materialRepository.getByTopicId(topicId)
                .stream()
                .map(MaterialMapper::toDTO)
                .collect(Collectors.toList());
    }

    // ================= UPDATE MATERIAL =================

    @Override
    public Integer updateMaterial(MaterialDTO dto, String userId) {

        List<String> uploadedFiles = new ArrayList<>();
        List<String> filesToDelete = new ArrayList<>();

        try {

            MaterialEntity material =
                    materialRepository.getByMaterialId(dto.getMaterialId());

            if (material == null) {
                return 0;
            }

            ClassroomEntity classroom = material.getClassroom();

            checkTeacherPermission(
                    classroom.getClassroomId(), userId, classroom
            );

            material.setTitle(dto.getTitle());
            material.setDescription(dto.getDescription());

            TopicEntity topic = getTopic(
                    dto.getTopicId(), classroom.getClassroomId()
            );

            material.setTopic(topic);

            // Remove selected attachments

            if (dto.getRemoveAttachmentIds() != null) {

                for (String attachmentId : dto.getRemoveAttachmentIds()) {

                    MaterialAttachmentEntity attachment =
                            attachmentRepository.getByAttachmentId(attachmentId);

                    if (attachment != null
                            && attachment.getMaterial().getMaterialId()
                                    .equals(material.getMaterialId())) {

                        if (attachment.getAttachmentType()
                                == MaterialAttachmentEntity.AttachmentType.FILE) {

                            filesToDelete.add(attachment.getAttachmentUrl());
                        }

                        attachmentRepository.deleteAttachment(attachmentId);
                        material.getAttachments().remove(attachment);
                    }
                }
            }

            // Add new attachments

            if (dto.getAttachments() != null) {

                for (MaterialAttachmentDTO attachmentDTO : dto.getAttachments()) {

                    MaterialAttachmentEntity attachment =
                            createAttachment(attachmentDTO, material, uploadedFiles);

                    attachmentRepository.saveAttachment(attachment);
                    material.getAttachments().add(attachment);
                }
            }

            materialRepository.updateMaterial(material);

            // Delete removed physical files after transaction commits

            deleteFilesAfterCommit(filesToDelete);

            return 1;

        } catch (RuntimeException e) {

            deleteUploadedFiles(uploadedFiles);
            throw e;
        }
    }

    // ================= DELETE MATERIAL =================

    @Override
    public Integer deleteMaterial(String materialId, String userId) {

        MaterialEntity material =
                materialRepository.getByMaterialId(materialId);

        if (material == null) {
            return 0;
        }

        ClassroomEntity classroom = material.getClassroom();

        checkTeacherPermission(
                classroom.getClassroomId(), userId, classroom
        );

        List<MaterialAttachmentEntity> attachments =
                attachmentRepository.getByMaterialId(materialId);

        List<String> filesToDelete = new ArrayList<>();

        for (MaterialAttachmentEntity attachment : attachments) {

            if (attachment.getAttachmentType()
                    == MaterialAttachmentEntity.AttachmentType.FILE) {

                filesToDelete.add(attachment.getAttachmentUrl());
            }
        }

        attachmentRepository.deleteByMaterialId(materialId);

        Integer result = materialRepository.deleteMaterial(materialId);

        if (result != null && result > 0) {
            deleteFilesAfterCommit(filesToDelete);
        }

        return result;
    }

    // ================= CREATE ATTACHMENT =================

    private MaterialAttachmentEntity createAttachment(
            MaterialAttachmentDTO dto,
            MaterialEntity material,
            List<String> uploadedFiles) {

        MaterialAttachmentEntity attachment =
                new MaterialAttachmentEntity();

        attachment.setAttachmentId(UUID.randomUUID().toString());
        attachment.setMaterial(material);

        MaterialAttachmentEntity.AttachmentType type;

        try {

            type = MaterialAttachmentEntity.AttachmentType.valueOf(
                    dto.getAttachmentType().toUpperCase()
            );

        } catch (Exception e) {

            throw new IllegalArgumentException("Invalid attachment type.");
        }

        attachment.setAttachmentType(type);

        if (type == MaterialAttachmentEntity.AttachmentType.FILE) {

            MultipartFile file = dto.getFile();

            if (file == null || file.isEmpty()) {
                throw new IllegalArgumentException("Please select a file.");
            }

            String originalName = file.getOriginalFilename();

            if (originalName == null || originalName.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid file name.");
            }

            originalName = originalName.replace("\\", "/");

            String fileName = Paths.get(originalName)
                    .getFileName()
                    .toString();

            int dotIndex = fileName.lastIndexOf(".");

            if (dotIndex < 0) {
                throw new IllegalArgumentException("Invalid file extension.");
            }

            String extension = fileName.substring(dotIndex).toLowerCase();
            String fileExtension = extension.substring(1);

            if (!fileExtension.matches(
                    "txt|pdf|jpg|jpeg|png|doc|docx|ppt|pptx|xls|xlsx")) {

                throw new IllegalArgumentException(
                        "File type is not allowed."
                );
            }

            String newFileName = UUID.randomUUID().toString() + extension;

            String realPath = MATERIAL_UPLOAD_PATH;

            System.out.println("Material Upload Path: " + realPath);

            try {

                Path uploadPath = Paths.get(realPath);

                Files.createDirectories(uploadPath);

                File destination = uploadPath
                        .resolve(newFileName)
                        .toFile();

                file.transferTo(destination);

                System.out.println("File Saved To: "
                        + destination.getAbsolutePath());

                System.out.println("File Exists: "
                        + destination.exists());

                String fileUrl = UPLOAD_FOLDER + "/" + newFileName;

                uploadedFiles.add(fileUrl);

                attachment.setAttachmentName(
                        fileName.length() > 225
                                ? fileName.substring(0, 225)
                                : fileName
                );

                attachment.setAttachmentUrl(fileUrl);

            } catch (IOException e) {

                throw new RuntimeException("File upload failed.", e);
            }

        } else {

            String url = dto.getAttachmentUrl();

            if (url == null || url.trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Attachment URL is required."
                );
            }

            url = url.trim();

            if (url.length() > 1000) {

                throw new IllegalArgumentException(
                        "Attachment URL is too long."
                );
            }

            // Validate URL: HTTP or HTTPS only

            try {

                java.net.URL parsedUrl = new java.net.URL(url);

                String protocol = parsedUrl.getProtocol();

                if (parsedUrl.getHost() == null
                        || (!"http".equalsIgnoreCase(protocol)
                        && !"https".equalsIgnoreCase(protocol))) {

                    throw new IllegalArgumentException(
                            "Only valid HTTP or HTTPS URLs are allowed."
                    );
                }

            } catch (java.net.MalformedURLException e) {

                throw new IllegalArgumentException(
                        "Invalid attachment URL."
                );
            }

            attachment.setAttachmentUrl(url);

            String name = dto.getAttachmentName();

            if (name == null || name.trim().isEmpty()) {
                name = url;
            }

            name = name.trim();

            // attachment_name column is varchar(225)

            if (name.length() > 225) {
                name = name.substring(0, 225);
            }

            attachment.setAttachmentName(name);
        }

        return attachment;
    }

    // ================= GET TOPIC =================

    private TopicEntity getTopic(String topicId, String classroomId) {

        if (topicId == null || topicId.trim().isEmpty()) {
            return null;
        }

        TopicEntity topic = topicRepository.getByTopicId(topicId);

        if (topic == null) {
            throw new IllegalArgumentException("Topic not found.");
        }

        if (!topic.getClassroom().getClassroomId().equals(classroomId)) {

            throw new IllegalArgumentException(
                    "Topic does not belong to this classroom."
            );
        }

        return topic;
    }

    // ================= TEACHER PERMISSION =================

    private void checkTeacherPermission(
            String classroomId,
            String userId,
            ClassroomEntity classroom) {

        // Classroom owner

        if (classroom.getUser() != null
                && classroom.getUser().getUserId().equals(userId)) {

            return;
        }

        // Active classroom teacher / co-teacher

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, userId
                );

        if (member == null || !"ACTIVE".equals(member.getStatus())) {

            throw new IllegalStateException(
                    "You do not have permission to manage materials."
            );
        }

        String role = member.getMemberRole();

        if (!"TEACHER".equals(role) && !"CO_TEACHER".equals(role)) {

            throw new IllegalStateException(
                    "Only teachers can manage materials."
            );
        }
    }

    // ================= DELETE PHYSICAL FILES =================

    private void deleteUploadedFiles(List<String> fileUrls) {

        if (fileUrls == null) {
            return;
        }

        String realPath = MATERIAL_UPLOAD_PATH;

        for (String url : fileUrls) {

            if (url == null || !url.startsWith(UPLOAD_FOLDER + "/")) {
                continue;
            }

            String fileName = url.substring(
                    (UPLOAD_FOLDER + "/").length()
            );

            // Prevent path traversal

            if (fileName.contains("/") || fileName.contains("\\")) {
                continue;
            }

            try {

                Path filePath = Paths.get(realPath).resolve(fileName);

                Files.deleteIfExists(filePath);

            } catch (IOException e) {

                e.printStackTrace();
            }
        }
    }

    // ================= DELETE AFTER TRANSACTION COMMIT =================

    private void deleteFilesAfterCommit(List<String> fileUrls) {

        if (fileUrls == null || fileUrls.isEmpty()) {
            return;
        }

        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {

                    @Override
                    public void afterCommit() {
                        deleteUploadedFiles(fileUrls);
                    }
                }
        );
    }
}
