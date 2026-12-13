
package com.spring.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.ClassroomDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.entity.ClassroomEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.ClassroomMapper;
import com.spring.repository.ClassMemberRepository;
import com.spring.repository.ClassroomRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ClassroomServiceImpl implements ClassroomService {

    private final ClassroomRepository classroomRepository;
    private final ClassMemberRepository memberRepository;
    private final UserRepository userRepository;

    private static final String CHARACTERS =
            "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    private static final SecureRandom random = new SecureRandom();

    @Override
    @Transactional
    public String createClass(ClassroomDTO dto, String userId) {

        // 1. Find logged-in user
        UserEntity user = userRepository.getByUserId(userId);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        // 2. Create Classroom Entity
        ClassroomEntity classroom = new ClassroomEntity();

        classroom.setClassroomId(UUID.randomUUID().toString());
        classroom.setName(dto.getName());
        classroom.setSection(dto.getSection());
        classroom.setSubject(dto.getSubject());
        classroom.setRoom(dto.getRoom());
        classroom.setDescription(dto.getDescription());
        classroom.setClassCode(generateClassCode());
        classroom.setCreatedAt(LocalDateTime.now());
        classroom.setUser(user);

        // 3. Save Classroom
        classroomRepository.saveClassroom(classroom);

        // 4. Add owner as TEACHER member
        ClassMemberEntity member = new ClassMemberEntity();

        member.setMemberId(UUID.randomUUID().toString());
        member.setMemberRole("TEACHER");
        member.setJoinedAt(LocalDateTime.now());
        member.setStatus("ACTIVE");
        member.setClassroom(classroom);
        member.setUser(user);

        memberRepository.saveMember(member);

        // 5. Return Classroom ID
        return classroom.getClassroomId();
    }

    private String generateClassCode() {

        String code;

        do {
            StringBuilder builder = new StringBuilder();

            for (int i = 0; i < 8; i++) {
                int index = random.nextInt(CHARACTERS.length());
                builder.append(CHARACTERS.charAt(index));
            }

            code = builder.toString();

        } while (classroomRepository.getByClassCode(code) != null);

        return code;
    }
    @Override
    @Transactional(readOnly = true)
    public ClassroomDTO getClassroomById(String classroomId) {

        ClassroomEntity classroom =
                classroomRepository.getByClassroomId(classroomId);

        if (classroom == null) {
            throw new RuntimeException("Classroom not found");
        }

        return ClassroomMapper.toDTO(classroom);
    }
    @Override
    @Transactional
    public void archiveClassroom(String classroomId, String userId) {

        ClassroomEntity classroom =
                classroomRepository.getByClassroomId(classroomId);

        if (classroom == null) {
            throw new RuntimeException("Classroom not found");
        }

        // Check classroom owner
        if (!classroom.getUser().getUserId().equals(userId)) {
            throw new RuntimeException(
                    "You are not allowed to archive this class");
        }

        classroom.setArchived(true);
    }

    @Override
    @Transactional
    public void unarchiveClassroom(String classroomId, String userId) {

        ClassroomEntity classroom =
                classroomRepository.getByClassroomId(classroomId);

        if (classroom == null) {
            throw new RuntimeException("Classroom not found");
        }

        // Check classroom owner
        if (!classroom.getUser().getUserId().equals(userId)) {
            throw new RuntimeException(
                    "You are not allowed to unarchive this class");
        }

        classroom.setArchived(false);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassroomDTO> getArchivedClassrooms(String userId) {

        List<ClassMemberEntity> members =
                memberRepository.getArchivedClassesByUserId(userId);

        List<ClassroomDTO> dtoList = new ArrayList<>();

        for (ClassMemberEntity member : members) {
            dtoList.add(ClassroomMapper.toDTO(member.getClassroom()));
        }

        return dtoList;
    }
    
    @Override
    @Transactional
    public void updateClassroom(
            String classroomId,
            ClassroomDTO dto,
            String userId) {

        // 1. Find classroom
        ClassroomEntity classroom =
                classroomRepository.getByClassroomId(classroomId);

        if (classroom == null) {
            throw new RuntimeException("Classroom not found");
        }

        // 2. Check classroom owner
        if (!classroom.getUser().getUserId().equals(userId)) {
            throw new RuntimeException(
                    "You are not allowed to edit this class");
        }

        // 3. Update classroom information
        classroom.setName(dto.getName());
        classroom.setSection(dto.getSection());
        classroom.setSubject(dto.getSubject());
        classroom.setRoom(dto.getRoom());
        classroom.setDescription(dto.getDescription());

    }
}
