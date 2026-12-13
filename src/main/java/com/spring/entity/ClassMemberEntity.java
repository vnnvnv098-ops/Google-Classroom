package com.spring.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
    name = "class_members",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uq_classroom_user",
            columnNames = {"classroom_id", "user_id"}
        )
    }
)
public class ClassMemberEntity {

    @Id
    @Column(name = "member_id", length = 36, nullable = false)
    private String memberId;

    @Column(
        name = "member_role",
        length = 45,
        nullable = false,
        columnDefinition = "VARCHAR(45) DEFAULT 'STUDENT'"
    )
    private String memberRole = "STUDENT";

    @Column(
        name = "joined_at",
        nullable = false
    )
    private LocalDateTime joinedAt;

    @Column(
        name = "status",
        length = 45,
        nullable = false
    )
    private String status = "ACTIVE";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classroom_id", nullable = false)
    private ClassroomEntity classroom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;
}