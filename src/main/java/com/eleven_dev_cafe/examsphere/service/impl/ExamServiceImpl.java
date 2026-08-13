package com.eleven_dev_cafe.examsphere.service.impl;

import com.eleven_dev_cafe.examsphere.exception.ResourceNotExistException;
import com.eleven_dev_cafe.examsphere.mapper.ExamMapper;
import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.ExamDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Category;
import com.eleven_dev_cafe.examsphere.model.entity.Exam;
import com.eleven_dev_cafe.examsphere.repository.CategoryRepository;
import com.eleven_dev_cafe.examsphere.repository.ExamRepository;
import com.eleven_dev_cafe.examsphere.service.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public ApiResponseDTO<Exam> createExam(ExamDTO examDTO) {
        Exam exam = ExamMapper.toEntity(examDTO);

        Category category = categoryRepository.findById(examDTO.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotExistException(
                                "Category not found with id: " + examDTO.getCategoryId()
                        )
                );

        exam.setCategory(category);

        Exam savedExam = examRepository.save(exam);

        return ApiResponseDTO.<Exam>builder()
                .success(true)
                .message("Exam created successfully")
                .data(savedExam)
                .build();
    }

    @Override
    public ApiResponseDTO<Exam> updateExam(
            Long id,
            ExamDTO exam) {

        Exam existingExam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotExistException(
                                "Exam not found with id: " + id
                        )
                );

        existingExam.setTitle(exam.getTitle());
        existingExam.setDescription(exam.getDescription());
        existingExam.setMaxMarks(exam.getMaxMarks());
        existingExam.setNumberOfQuestions(
                exam.getNumberOfQuestions()
        );
        existingExam.setDuration(exam.getDuration());
        existingExam.setActive(exam.isActive());

        if (exam.getCategoryId() != null) {

            Long categoryId = exam.getCategoryId();

            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() ->
                            new ResourceNotExistException(
                                    "Category not found with id: "
                                            + categoryId
                            )
                    );

            existingExam.setCategory(category);
        }

        Exam updatedExam = examRepository.save(existingExam);

        return ApiResponseDTO.<Exam>builder()
                .success(true)
                .message("Exam updated successfully")
                .data(updatedExam)
                .build();
    }

    @Override
    public void deleteExam(Long id) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotExistException(
                                "Exam not found with id: " + id
                        )
                );

        examRepository.delete(exam);

        ApiResponseDTO.<Void>builder()
                .success(true)
                .message("Exam deleted successfully")
                .data(null)
                .build();
    }

    @Override
    public ApiResponseDTO<List<Exam>> getAllExams() {

        List<Exam> exams = examRepository.findAll();

        return ApiResponseDTO.<List<Exam>>builder()
                .success(true)
                .message("Exams fetched successfully")
                .data(exams)
                .build();
    }

    @Override
    public ApiResponseDTO<Exam> getExamById(Long id) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotExistException(
                                "Exam not found with id: " + id
                        )
                );

        return ApiResponseDTO.<Exam>builder()
                .success(true)
                .message("Exam fetched successfully")
                .data(exam)
                .build();
    }

    @Override
    public ApiResponseDTO<List<Exam>> getExamsByCategory(
            Long categoryId) {

        if (!categoryRepository.existsById(categoryId)) {
            throw new ResourceNotExistException(
                    "Category not found with id: " + categoryId
            );
        }

        List<Exam> exams =
                examRepository.findByCategoryId(categoryId);

        return ApiResponseDTO.<List<Exam>>builder()
                .success(true)
                .message("Exams fetched successfully")
                .data(exams)
                .build();
    }
}