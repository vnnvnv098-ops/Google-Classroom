
package com.spring.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "material_attachments")
public class MaterialAttachmentEntity {

    @Id
    @Column(name = "attachment_id", length = 36, nullable = false)
    private String attachmentId;

    @Enumerated(EnumType.STRING)
    @Column(name = "attachment_type", nullable = false)
    private AttachmentType attachmentType;

    @Column(name = "attachment_name", length = 225, nullable = false)
    private String attachmentName;

    @Column(name = "attachment_url", length = 1000, nullable = false)
    private String attachmentUrl;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "materials_id", nullable = false)
    private MaterialEntity material;

    public enum AttachmentType {
        FILE,
        YOUTUBE,
        LINK
    }
}
