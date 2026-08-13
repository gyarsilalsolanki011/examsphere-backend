package com.eleven_dev_cafe.examsphere.repository;

import com.eleven_dev_cafe.examsphere.model.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByExamId(Long examId);
}
