
package com.spring.service;

import java.util.List;

import com.spring.dto.QuestionResponseDTO;
import com.spring.entity.QuestionResponseEntity.ResponseStatus;

public interface QuestionResponseService {

    // Create Response
    String createResponse(QuestionResponseDTO dto);

    // Get Response By ID
    QuestionResponseDTO getByResponseId(String responseId);

    // Get Responses By Question ID
    List<QuestionResponseDTO> getResponsesByQuestionId(String questionId);

    // Get Responses By User ID
    List<QuestionResponseDTO> getResponsesByUserId(String userId);

    // Get Response By Question ID And User ID
    QuestionResponseDTO getByQuestionIdAndUserId(
            String questionId, String userId);

    // Get Responses By Classroom ID And Status
    List<QuestionResponseDTO> getResponsesByClassroomIdAndStatus(
            String classroomId, ResponseStatus status);

    // Update Response
    boolean updateResponse(QuestionResponseDTO dto);

    // Delete Response
    boolean deleteResponse(String responseId);

    // Student Submit Response
    String submitStudentResponse(QuestionResponseDTO dto);
}
