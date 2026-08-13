package com.eleven_dev_cafe.examsphere.repository;

import com.eleven_dev_cafe.examsphere.model.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
