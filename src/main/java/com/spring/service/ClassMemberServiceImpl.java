
package com.spring.service;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.ClassMemberDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.entity.ClassroomEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.ClassMemberMapper;
import com.spring.repository.ClassMemberRepository;
import com.spring.repository.ClassroomRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ClassMemberServiceImpl implements ClassMemberService {

    private final ClassMemberRepository memberRepository;
    private final ClassroomRepository classroomRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public String joinClass(String classCode, String userId) {

        // 1. Find classroom by class code
        ClassroomEntity classroom =
                classroomRepository.getByClassCode(classCode.trim());

        if (classroom == null) {
            throw new RuntimeException("Invalid class code");
        }
        
     // Check archived classroom
        if (classroom.isArchived()) {
            throw new RuntimeException(
                    "This class has been archived");
        }

        // 2. Find logged-in user
        UserEntity user = userRepository.getByUserId(userId);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        // 3. Prevent classroom owner from joining as student
        if (classroom.getUser().getUserId().equals(userId)) {
            throw new RuntimeException(
                    "You are already the classroom owner");
        }

        // 4. Check existing membership
        ClassMemberEntity existingMember =
                memberRepository.getByClassroomIdAndUserId(
                        classroom.getClassroomId(), userId);

        if (existingMember != null) {

            if ("ACTIVE".equals(existingMember.getStatus())) {
                throw new RuntimeException(
                        "You have already joined this class");
            }

            throw new RuntimeException(
                    "You were removed from this class. "
                  + "Please contact the teacher.");
        }

        // 5. Create new student membership
        ClassMemberEntity member = new ClassMemberEntity();

        member.setMemberId(UUID.randomUUID().toString());
        member.setMemberRole("STUDENT");
        member.setJoinedAt(LocalDateTime.now());
        member.setStatus("ACTIVE");
        member.setClassroom(classroom);
        member.setUser(user);

        // 6. Save membership
        return memberRepository.saveMember(member);
    }
    @Override
    @Transactional(readOnly = true)
    public List<ClassMemberEntity> getClassesByUserId(String userId) {

        return memberRepository.getClassesByUserId(userId);
    }
    @Override
    @Transactional(readOnly = true)
    public ClassMemberEntity getActiveMemberByClassroomIdAndUserId(
            String classroomId, String userId) {

        return memberRepository.getActiveMemberByClassroomIdAndUserId(
                classroomId, userId);
    }
    @Override
    @Transactional(readOnly = true)
    public List<ClassMemberDTO> getTeachersByClassroomId(String classroomId) {

        List<ClassMemberEntity> entities =
                memberRepository.getTeachersByClassroomId(classroomId);

        List<ClassMemberDTO> dtoList = new ArrayList<>();

        for (ClassMemberEntity entity : entities) {
            dtoList.add(ClassMemberMapper.toDTO(entity));
        }

        return dtoList;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassMemberDTO> getStudentsByClassroomId(String classroomId) {

        List<ClassMemberEntity> entities =
                memberRepository.getStudentsByClassroomId(classroomId);

        List<ClassMemberDTO> dtoList = new ArrayList<>();

        for (ClassMemberEntity entity : entities) {
            dtoList.add(ClassMemberMapper.toDTO(entity));
        }

        return dtoList;
    }
    @Override
    @Transactional(readOnly = true)
    public List<ClassMemberEntity> getArchivedClassesByUserId(
            String userId) {

        return memberRepository.getArchivedClassesByUserId(userId);
    }
}
