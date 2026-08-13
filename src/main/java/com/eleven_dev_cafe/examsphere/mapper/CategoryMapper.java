package com.eleven_dev_cafe.examsphere.mapper;

import com.eleven_dev_cafe.examsphere.model.dto.CategoryDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Category;

public class CategoryMapper {
    public static CategoryDTO toDTO(Category category) {
        if (category == null) {
            return null;
        }
        return CategoryDTO.builder()
                .title(category.getTitle())
                .description(category.getDescription())
                .build();
    }

    public static Category toEntity(CategoryDTO categoryDTO) {
        if (categoryDTO == null) {
            return null;
        }
        return Category.builder()
                .title(categoryDTO.getTitle())
                .description(categoryDTO.getDescription())
                .build();
    }
}
