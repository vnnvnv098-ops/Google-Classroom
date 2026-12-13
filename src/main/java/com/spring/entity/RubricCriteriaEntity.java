package com.spring.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "rubric_criteria")
@IdClass(RubricCriteriaId.class)
public class RubricCriteriaEntity {

    @Id
    @Column(name = "criteria", length = 36, nullable = false)
    private String criteria;

    @Column(name = "criteria_name", length = 255, nullable = false)
    private String criteriaName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Id
    @Column(name = "max_points", precision = 8, scale = 2, nullable = false)
    private BigDecimal maxPoints;

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "created_at", nullable = false,
            insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at",
            insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rubrics_id", nullable = false)
    private RubricEntity rubric;
}