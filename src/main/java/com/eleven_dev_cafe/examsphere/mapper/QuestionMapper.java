package com.eleven_dev_cafe.examsphere.mapper;

import com.eleven_dev_cafe.examsphere.model.dto.QuestionDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Question;

public class QuestionMapper {

    public static Question toEntity(QuestionDTO dto) {

        return Question.builder()
                .content(dto.getContent())
                .option1(dto.getOption1())
                .option2(dto.getOption2())
                .option3(dto.getOption3())
                .option4(dto.getOption4())
                .answer(dto.getAnswer())
                .build();
    }

    public static QuestionDTO toDTO(Question question) {

        return QuestionDTO.builder()
                .content(question.getContent())
                .option1(question.getOption1())
                .option2(question.getOption2())
                .option3(question.getOption3())
                .option4(question.getOption4())
                .answer(question.getAnswer())
                .examId(
                        question.getExam() != null
                                ? question.getExam().getId()
                                : null
                )
                .build();
    }
}
