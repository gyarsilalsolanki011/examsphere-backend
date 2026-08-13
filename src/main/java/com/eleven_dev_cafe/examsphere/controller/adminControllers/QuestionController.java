package com.eleven_dev_cafe.examsphere.controller.adminControllers;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.QuestionDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Question;
import com.eleven_dev_cafe.examsphere.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/questions")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN').or hasRole('SUPER_ADMIN')")
public class QuestionController {

    private final QuestionService questionService;

    // Add Question
    @PostMapping("/add")
    public ResponseEntity<ApiResponseDTO<Question>> addQuestion(
            @RequestBody QuestionDTO question){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(questionService.addQuestion(question));
    }

    // Update Question
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Question>> updateQuestion(
            @PathVariable Long id,
            @RequestBody QuestionDTO question){

        return ResponseEntity.ok(
                questionService.updateQuestion(id, question)
        );
    }

    // Delete Question
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<String>> deleteQuestion(
            @PathVariable Long id){

        questionService.deleteQuestion(id);
        return ResponseEntity.ok(new ApiResponseDTO<>(true, "Question deleted successfully", "With id: "+id.toString()));
    }

    // Get Questions of Exam
    @GetMapping("/exam/{examId}")
    public ResponseEntity<ApiResponseDTO<List<Question>>> getQuestionsByExam(
            @PathVariable Long examId){

        return ResponseEntity.ok(
                questionService.getQuestionsByExam(examId)
        );
    }

    // Get Question By Id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Question>> getQuestionById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                questionService.getQuestionById(id)
        );
    }

    // Get All Questions
    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<Question>>> getAllQuestions(){

        return ResponseEntity.ok(
                questionService.getAllQuestions()
        );
    }
}
