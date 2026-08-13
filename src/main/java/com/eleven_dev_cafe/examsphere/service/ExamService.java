package com.eleven_dev_cafe.examsphere.service;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.ExamDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Exam;

import java.util.List;

public interface ExamService {
    ApiResponseDTO<Exam> createExam(ExamDTO exam);

    ApiResponseDTO<Exam> updateExam(Long id, ExamDTO exam);

    void deleteExam(Long id);

    ApiResponseDTO<List<Exam>> getAllExams();

    ApiResponseDTO<Exam> getExamById(Long id);

    ApiResponseDTO<List<Exam>> getExamsByCategory(Long categoryId);
}
