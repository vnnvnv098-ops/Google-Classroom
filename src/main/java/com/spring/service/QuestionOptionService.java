package com.spring.service;

import java.util.List;

import com.spring.dto.QuestionOptionDTO;

public interface QuestionOptionService {

    // Create Option
    public String createOption(QuestionOptionDTO dto);

    // Get Option By ID
    public QuestionOptionDTO getByOptionId(String optionId);

    // Get Options By Question ID
    public List<QuestionOptionDTO> getOptionsByQuestionId(
            String questionId);

    // Update Option
    public boolean updateOption(QuestionOptionDTO dto);

    // Delete Option
    public boolean deleteOption(String optionId);
}