package com.eleven_dev_cafe.examsphere.controller.adminControllers;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.ExamDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Exam;
import com.eleven_dev_cafe.examsphere.service.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/exams")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN').or hasRole('SUPER_ADMIN')")
public class ExamController {

    private final ExamService examService;

    // Create Exam
    @PostMapping("create")
    public ResponseEntity<ApiResponseDTO<Exam>> createExam(
            @RequestBody ExamDTO exam){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(examService.createExam(exam));
    }

    // Update Exam
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Exam>> updateExam(
            @PathVariable Long id,
            @RequestBody ExamDTO exam){

        return ResponseEntity.ok(
                examService.updateExam(id, exam)
        );
    }

    // Delete Exam
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<String>> deleteExam(
            @PathVariable Long id){

        examService.deleteExam(id);
        return ResponseEntity.ok(new ApiResponseDTO<>(true, "Exam deleted successfully", "With id: "+id.toString()));
    }

    // Get All Exams
    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<Exam>>> getAllExams(){

        return ResponseEntity.ok(
                examService.getAllExams()
        );
    }

    // Get Exam By Id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Exam>> getExamById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                examService.getExamById(id)
        );
    }

    // Get Exams By Category
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponseDTO<List<Exam>>> getExamsByCategory(
            @PathVariable Long categoryId){

        return ResponseEntity.ok(
                examService.getExamsByCategory(categoryId)
        );
    }
}
