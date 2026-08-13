package com.eleven_dev_cafe.examsphere.service;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.CategoryDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Category;

import java.util.List;

public interface CategoryService {
    ApiResponseDTO<Category> createCategory(CategoryDTO category);

    ApiResponseDTO<Category> updateCategory(Long id, CategoryDTO category);

    void deleteCategory(Long id);

    ApiResponseDTO<List<Category>> getAllCategories();

    ApiResponseDTO<Category> getCategoryById(Long id);
}
