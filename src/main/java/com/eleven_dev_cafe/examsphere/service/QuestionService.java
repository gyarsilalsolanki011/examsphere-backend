package com.eleven_dev_cafe.examsphere.service;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.QuestionDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Question;

import java.util.List;

public interface QuestionService {

    ApiResponseDTO<Question> addQuestion(QuestionDTO question);

    ApiResponseDTO<Question> updateQuestion(
            Long id,
            QuestionDTO question
    );

    void deleteQuestion(Long id);

    ApiResponseDTO<Question> getQuestionById(Long id);

    ApiResponseDTO<List<Question>> getAllQuestions();

    ApiResponseDTO<List<Question>> getQuestionsByExam(Long examId);
}
