package com.eleven_dev_cafe.examsphere.service.impl;

import com.eleven_dev_cafe.examsphere.exception.ResourceNotExistException;
import com.eleven_dev_cafe.examsphere.mapper.QuestionMapper;
import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.QuestionDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Exam;
import com.eleven_dev_cafe.examsphere.model.entity.Question;
import com.eleven_dev_cafe.examsphere.repository.ExamRepository;
import com.eleven_dev_cafe.examsphere.repository.QuestionRepository;
import com.eleven_dev_cafe.examsphere.service.QuestionService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final ExamRepository examRepository;

    @Override
    public ApiResponseDTO<Question> addQuestion(
            QuestionDTO questionDTO) {

        Question question = QuestionMapper.toEntity(questionDTO);

        Exam exam = examRepository.findById(questionDTO.getExamId())
                .orElseThrow(() ->
                        new ResourceNotExistException(
                                "Exam not found with id: " + questionDTO.getExamId()
                        )
                );

        question.setExam(exam);

        Question savedQuestion =
                questionRepository.save(question);

        return ApiResponseDTO.<Question>builder()
                .success(true)
                .message("Question added successfully")
                .data(savedQuestion)
                .build();
    }

    @Override
    public ApiResponseDTO<Question> updateQuestion(
            Long id,
            QuestionDTO question) {

        Question existingQuestion =
                questionRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotExistException(
                                        "Question not found with id: "
                                                + id
                                )
                        );

        existingQuestion.setContent(question.getContent());
        existingQuestion.setOption1(question.getOption1());
        existingQuestion.setOption2(question.getOption2());
        existingQuestion.setOption3(question.getOption3());
        existingQuestion.setOption4(question.getOption4());
        existingQuestion.setAnswer(question.getAnswer());

        if (question.getExamId() != null) {

            Long examId = question.getExamId();

            Exam exam = examRepository.findById(examId)
                    .orElseThrow(() ->
                            new ResourceNotExistException(
                                    "Exam not found with id: "
                                            + examId
                            )
                    );

            existingQuestion.setExam(exam);
        }

        Question updatedQuestion =
                questionRepository.save(existingQuestion);

        return ApiResponseDTO.<Question>builder()
                .success(true)
                .message("Question updated successfully")
                .data(updatedQuestion)
                .build();
    }

    @Override
    public void deleteQuestion(Long id) {

        Question question =
                questionRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotExistException(
                                        "Question not found with id: "
                                                + id
                                )
                        );

        questionRepository.delete(question);

        ApiResponseDTO.<Void>builder()
                .success(true)
                .message("Question deleted successfully")
                .data(null)
                .build();
    }

    @Override
    public ApiResponseDTO<Question> getQuestionById(Long id) {

        Question question =
                questionRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotExistException(
                                        "Question not found with id: "
                                                + id
                                )
                        );

        return ApiResponseDTO.<Question>builder()
                .success(true)
                .message("Question fetched successfully")
                .data(question)
                .build();
    }

    @Override
    public ApiResponseDTO<List<Question>> getAllQuestions() {

        List<Question> questions =
                questionRepository.findAll();

        return ApiResponseDTO.<List<Question>>builder()
                .success(true)
                .message("Questions fetched successfully")
                .data(questions)
                .build();
    }

    @Override
    public ApiResponseDTO<List<Question>> getQuestionsByExam(
            Long examId) {

        if (!examRepository.existsById(examId)) {
            throw new ResourceNotExistException(
                    "Exam not found with id: " + examId
            );
        }

        List<Question> questions =
                questionRepository.findByExamId(examId);

        return ApiResponseDTO.<List<Question>>builder()
                .success(true)
                .message("Questions fetched successfully")
                .data(questions)
                .build();
    }
}