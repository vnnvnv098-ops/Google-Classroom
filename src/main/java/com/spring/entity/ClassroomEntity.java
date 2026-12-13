
package com.spring.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "classrooms")
public class ClassroomEntity {

    @Id
    @Column(name = "classroom_id", length = 36, nullable = false)
    private String classroomId;

    @Column(name = "name", length = 150, nullable = false)
    private String name;

    @Column(name = "section", length = 100)
    private String section;

    @Column(name = "subject", length = 100)
    private String subject;

    @Column(name = "room", length = 100)
    private String room;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "class_code", length = 45, unique = true)
    private String classCode;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "is_archived", nullable = false)
    private boolean archived = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id", nullable = false)
    private UserEntity user;
}
