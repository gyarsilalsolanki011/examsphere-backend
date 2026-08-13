package com.eleven_dev_cafe.examsphere.mapper;

import com.eleven_dev_cafe.examsphere.model.dto.ExamDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Exam;

public class ExamMapper {
    public static Exam toEntity(ExamDTO dto) {

        return Exam.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .maxMarks(dto.getMaxMarks())
                .numberOfQuestions(dto.getNumberOfQuestions())
                .duration(dto.getDuration())
                .active(dto.isActive())
                .build();
    }

    public static ExamDTO toDTO(Exam exam) {

        return ExamDTO.builder()
                .title(exam.getTitle())
                .description(exam.getDescription())
                .maxMarks(exam.getMaxMarks())
                .numberOfQuestions(exam.getNumberOfQuestions())
                .duration(exam.getDuration())
                .active(exam.isActive())
                .categoryId(
                        exam.getCategory() != null
                                ? exam.getCategory().getId()
                                : null
                )
                .build();
    }
}
