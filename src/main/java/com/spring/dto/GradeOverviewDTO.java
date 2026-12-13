
package com.spring.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GradeOverviewDTO {

    private String userId;
    private String userName;

    private List<GradeCellDTO> grades = new ArrayList<>();
}
