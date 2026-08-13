package com.eleven_dev_cafe.examsphere.service.impl;

import com.eleven_dev_cafe.examsphere.exception.ResourceNotExistException;
import com.eleven_dev_cafe.examsphere.mapper.CategoryMapper;
import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.CategoryDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Category;
import com.eleven_dev_cafe.examsphere.repository.CategoryRepository;
import com.eleven_dev_cafe.examsphere.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public ApiResponseDTO<Category> createCategory(CategoryDTO category) {

        Category savedCategory = categoryRepository.save(CategoryMapper.toEntity(category));

        return ApiResponseDTO.<Category>builder()
                .success(true)
                .message("Category created successfully")
                .data(savedCategory)
                .build();
    }

    @Override
    public ApiResponseDTO<Category> updateCategory(
            Long id,
            CategoryDTO category) {

        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotExistException(
                                "Category not found with id: " + id
                        )
                );

        existingCategory.setTitle(category.getTitle());
        existingCategory.setDescription(category.getDescription());

        Category updatedCategory =
                categoryRepository.save(existingCategory);

        return ApiResponseDTO.<Category>builder()
                .success(true)
                .message("Category updated successfully")
                .data(updatedCategory)
                .build();
    }

    @Override
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotExistException(
                                "Category not found with id: " + id
                        )
                );

        categoryRepository.delete(category);

        ApiResponseDTO.<Void>builder()
                .success(true)
                .message("Category deleted successfully")
                .data(null)
                .build();
    }

    @Override
    public ApiResponseDTO<List<Category>> getAllCategories() {

        List<Category> categories = categoryRepository.findAll();

        return ApiResponseDTO.<List<Category>>builder()
                .success(true)
                .message("Categories fetched successfully")
                .data(categories)
                .build();
    }

    @Override
    public ApiResponseDTO<Category> getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotExistException(
                                "Category not found with id: " + id
                        )
                );

        return ApiResponseDTO.<Category>builder()
                .success(true)
                .message("Category fetched successfully")
                .data(category)
                .build();
    }
}

