package com.spring.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

public class RubricCriteriaId implements Serializable {

    private String criteria;
    private BigDecimal maxPoints;

    public RubricCriteriaId() {
    }

    public RubricCriteriaId(String criteria, BigDecimal maxPoints) {
        this.criteria = criteria;
        this.maxPoints = maxPoints;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof RubricCriteriaId)) return false;

        RubricCriteriaId that = (RubricCriteriaId) obj;

        return Objects.equals(criteria, that.criteria)
                && maxPoints != null
                && that.maxPoints != null
                && maxPoints.compareTo(that.maxPoints) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                criteria,
                maxPoints == null ? null : maxPoints.stripTrailingZeros()
        );
    }
}