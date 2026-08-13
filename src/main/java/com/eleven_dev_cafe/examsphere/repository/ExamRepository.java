package com.eleven_dev_cafe.examsphere.repository;

import com.eleven_dev_cafe.examsphere.model.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Long> {
    List<Exam> findByCategoryId(Long categoryId);
}
